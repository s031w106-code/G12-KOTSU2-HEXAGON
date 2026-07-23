import requests
import sqlite3
import os

# ==========================
# データベース接続
# ==========================
db_path = os.path.join(os.path.dirname(__file__), "weather_info.db")
conn = sqlite3.connect(db_path)
cur = conn.cursor()

# テーブル作成
cur.execute("""
CREATE TABLE IF NOT EXISTS weather_info(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    report_datetime TEXT,
    area TEXT,
    weather_today TEXT,
    wind_today TEXT,
    wave_today TEXT,
    pop_today TEXT
)
""")

# 古いデータを削除
cur.execute("DELETE FROM weather_info")

# ==========================
# API取得
# ==========================
url = "https://www.jma.go.jp/bosai/forecast/data/forecast/030000.json"

response = requests.get(url)
response.raise_for_status()

data = response.json()

report_datetime = data[0]["reportDatetime"]

weather_areas = data[0]["timeSeries"][0]["areas"]
pop_areas = data[0]["timeSeries"][1]["areas"]

print("天気情報を取得中...\n")

count = 0

# ==========================
# データベース作成
# ==========================

for i in range(len(weather_areas)):

    area = weather_areas[i]

    area_name = area["area"]["name"]
    weather_today = area["weathers"][0]
    wind_today = area["winds"][0]
    wave_today = area.get("waves", ["なし"])[0]
    pop_today = pop_areas[i]["pops"][0]

    cur.execute("""
        INSERT INTO weather_info(
            report_datetime,
            area,
            weather_today,
            wind_today,
            wave_today,
            pop_today
        )
        VALUES(?,?,?,?,?,?)
    """, (
        report_datetime,
        area_name,
        weather_today,
        wind_today,
        wave_today,
        pop_today
    ))

    count += 1

# ==========================
# コンソールに出力
# ==========================

    print(f"登録 {count}")
    print("発表日時 :", report_datetime)
    print("地域     :", area_name)
    print("天気     :", weather_today)
    print("風       :", wind_today)
    print("波       :", wave_today)
    print("降水確率 :", pop_today + "%")
    print("-" * 40)

conn.commit()
conn.close()

print(f"\n{count}件の天気情報を保存しました。")