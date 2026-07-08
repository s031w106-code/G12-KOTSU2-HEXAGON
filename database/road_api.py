import requests
from bs4 import BeautifulSoup
import sqlite3

# ==========================
# データベース接続
# ==========================
conn = sqlite3.connect("G12-KOTSU2-HEXAGON-main/database/road_info.db")
cur = conn.cursor()

# テーブル作成
cur.execute("""
CREATE TABLE IF NOT EXISTS road_info(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    regulation TEXT,
    road TEXT,
    place TEXT,
    period TEXT,
    reason TEXT,
    note TEXT
)
""")

# 前回取得したデータを削除（最新データだけ保持）
cur.execute("DELETE FROM road_info")

# ==========================
# API取得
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
# 道路規制情報取得
# ==========================
for tag in inputs:

    name = tag.get("name")

    if name and name.startswith("ICON_HTML"):

        html = tag.get("value")

        soup2 = BeautifulSoup(html, "html.parser")

        lines = [line.strip() for line in soup2.get_text("\n").split("\n") if line.strip()]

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
            if line.startswith("期間"):
                mode = "period"
                period = line
                
            elif line.startswith("原因"):
                mode = "reason"
                reason = line
                
            elif line.startswith("備考"):
                mode = "note"
                note = line
                
            elif line.startswith("問合先"):
                mode = ""
                
            else:
                if mode == "period":
                    period += "\n" + line
                elif mode == "reason":
                    reason += "\n" + line
                elif mode == "note":
                    note += "\n" + line

        # データベースへ保存
        cur.execute("""
            INSERT INTO road_info
            (
                regulation,
                road,
                place,
                period,
                reason,
                note
            )
            VALUES(?,?,?,?,?,?)
        """,
        (
            regulation,
            road,
            place,
            period,
            reason,
            note
        ))

        count += 1

        print(f"登録 {count}")
        print("規制 :", regulation)
        print("路線 :", road)
        print("場所 :", place)
        print("----------------------------")

# ==========================
# 保存
# ==========================
conn.commit()
conn.close()

print("\n=========================")
print(f"{count}件の道路情報を保存しました。")
print("データベース名：road_info.db")
print("=========================")