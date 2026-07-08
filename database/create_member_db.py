import sqlite3

# 会員情報データベースへ接続（無ければ作成）
conn = sqlite3.connect("./database/member_info.db")

cur = conn.cursor()

# 会員テーブルを作成
cur.execute("""
CREATE TABLE IF NOT EXISTS member(
    member_id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    password_hash TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    role TEXT NOT NULL,
    status TEXT NOT NULL
)
""")

conn.commit()
conn.close()

print("member_info.db を作成しました。")