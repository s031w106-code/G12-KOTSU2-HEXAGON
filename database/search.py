import sqlite3
import os

# データベース接続
db_path = os.path.join(os.path.dirname(__file__), "road_info.db")
conn = sqlite3.connect(db_path)
cur = conn.cursor()

# 検索キーワード入力
keyword = input("検索したい市町村・道路名を入力してください：")

# SQL検索
cur.execute("""
SELECT
    regulation,
    road,
    place,
    period,
    reason,
    note
FROM road_info
WHERE
    place LIKE ?
    OR road LIKE ?
    OR regulation LIKE ?
""",
(
    "%" + keyword + "%",
    "%" + keyword + "%",
    "%" + keyword + "%"
))

rows = cur.fetchall()

print("\n========================")

# 道路情報がない場合
if len(rows) == 0:
    print("該当する道路情報はありません。")

# 道路情報がある場合
else:
    print(f"検索結果：{len(rows)}件\n")

    for row in rows:

        print("規制　：", row[0])
        print("路線　：", row[1])
        print("場所　：", row[2])
        print("期間　：", row[3])
        print("原因　：", row[4])
        print("備考　：", row[5])

        print("-" * 60)

conn.close()