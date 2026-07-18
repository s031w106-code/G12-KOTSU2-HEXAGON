import requests
from bs4 import BeautifulSoup
import sqlite3
import re
import os


# ==========================
# データベース作成
# ==========================

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
db_path = os.path.join(BASE_DIR, "road_info.db")

if os.path.exists(db_path):
    os.remove(db_path)
    print("古いデータベースを削除しました")

conn = sqlite3.connect(db_path)
cur = conn.cursor()


cur.execute("""
CREATE TABLE road_info(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    regulation TEXT,
    road TEXT,
    place TEXT,
    period TEXT,
    reason TEXT,
    note TEXT,
    latitude REAL,
    longitude REAL
)
""")

print("新しいデータベースを作成しました\n")


# ==========================
# HTML取得
# ==========================

url = "https://www.douro.com/info.php"

headers = {
    "User-Agent": "Mozilla/5.0"
}

response = requests.get(url, headers=headers)
response.encoding = "shift_jis"

soup = BeautifulSoup(response.text, "html.parser")

inputs = soup.find_all("input")


print("道路情報を取得中...\n")


count = 0


# ==========================
# 道路情報取得
# ==========================

for tag in inputs:

    name = tag.get("name")

    if name and name.startswith("ICON_HTML"):

        html = tag.get("value")

        soup2 = BeautifulSoup(html, "html.parser")

        lines = [
            line.strip()
            for line in soup2.get_text("\n").split("\n")
            if line.strip()
        ]

        if len(lines) < 3:
            continue

        regulation = lines[0]
        road = lines[1]
        place = lines[2]

        period = ""
        reason = ""
        note = ""

        mode = ""

        for line in lines:

            # 期間
            if line.startswith("期間"):
                mode = "period"
                period = line.replace("期間：", "").strip()

            # 原因
            elif line.startswith("原因"):
                mode = "reason"
                reason = line.replace("原因：", "").strip()

            # 備考
            elif line.startswith("備考"):
                mode = "note"
                note = line.replace("備考：", "").strip()

            # 問い合わせ先
            elif line.startswith("問合先"):
                mode = "note"
                note += "\n\n" + line.strip()

            # その他の行
            else:
                if mode == "period":
                    period += "\n" + line.strip()

                elif mode == "reason":
                    reason += "\n" + line.strip()

                elif mode == "note":
                    note += "\n" + line.strip()


                    
        # ======================
        # 緯度経度取得
        # ======================
             
        latitude = None
        longitude = None
            
        route_name = name.replace("ICON_HTML", "KISEI_ROUTE")
        route = soup.find("input", {"name": route_name})
            
        if route:
            route_value = route.get("value", "")
                
            # 最初の座標を取得
            match = re.search(
                r"\(\s*([-\d\.]+)\s*,\s*([-\d\.]+)\s*\)",
                route_value
                )
                
        if match:
            latitude = float(match.group(1))
            longitude = float(match.group(2))
                
            print(f"{count+1}件目")
            print("HTML名 :", name)
            print("座標名 :", route_name)
            print("位置 :", latitude, longitude)
            print("----------------")


        # ======================
        # DB保存
        # ======================

        cur.execute("""
        INSERT INTO road_info
        (
            regulation,
            road,
            place,
            period,
            reason,
            note,
            latitude,
            longitude
        )
        VALUES(?,?,?,?,?,?,?,?)
        """,
        (
            regulation,
            road,
            place,
            period,
            reason,
            note,
            latitude,
            longitude
        ))


        count += 1


# ==========================
# 終了
# ==========================

conn.commit()
conn.close()

print()
print("======================")
print(f"{count}件の道路情報を保存しました")
print("データベース: road_info.db")
print("======================")