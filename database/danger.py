import sqlite3
from datetime import datetime
import os

# ==========================
# データベース接続
# ==========================
db_path = os.path.join(os.path.dirname(__file__), "danger_info.db")
conn = sqlite3.connect(db_path)
cur = conn.cursor()

# ==========================
# テーブル作成
# ==========================
cur.execute("""
CREATE TABLE IF NOT EXISTS danger_info(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    place TEXT,
    danger_type TEXT,
    detail TEXT,
    latitude REAL,
    longitude REAL,
    post_datetime TEXT
)
""")

# ==========================
# 投稿データ（テスト用）
# ==========================
place = "奥州市江刺"

danger_type = "冠水"

detail = "道路が冠水しており、通行しづらい状況です。"

latitude = 39.144

longitude = 141.139

# ==========================
# 投稿日時
# ==========================
post_datetime = datetime.now().strftime("%Y-%m-%d %H:%M:%S")

# ==========================
# データベースへ保存
# ==========================
cur.execute("""
INSERT INTO danger_info(
    place,
    danger_type,
    detail,
    latitude,
    longitude,
    post_datetime
)
VALUES(?,?,?,?,?,?)
""",
(
    place,
    danger_type,
    detail,
    latitude,
    longitude,
    post_datetime
))

conn.commit()

print("投稿が完了しました。")

# ==========================
# 保存内容を確認
# ==========================
print("\n【登録内容】")

cur.execute("SELECT * FROM danger_info")

rows = cur.fetchall()

for row in rows:

    print("----------------------------")
    print("ID      :", row[0])
    print("場所    :", row[1])
    print("危険種類:", row[2])
    print("詳細    :", row[3])
    print("緯度    :", row[4])
    print("経度    :", row[5])
    print("投稿日時:", row[6])

conn.close()