# n次元魔方陣をすべて求めるプログラム


def magic_square(n):
    # 魔方陣の一列の和
    magic_sum = n * (n * n + 1) // 2

    # 盤面
    board = [[0] * n for _ in range(n)]
    # 使用した数字を管理する配列
    used = [False] * (n * n + 1)

    # 行・列・対角線の和
    row_sum = [0] * n
    col_sum = [0] * n
    diag1 = 0
    diag2 = 0

    # 完成した魔方陣を保存するリスト
    results = []

    # 深さ優先探索
    def dfs(r, c):
        nonlocal diag1, diag2

        # すべての行を埋め終わったら和を確認
        if r == n:
            # 行のチェック
            for s in row_sum:
                if s != magic_sum:
                    return

            # 列のチェック
            for s in col_sum:
                if s != magic_sum:
                    return

            # 対角線
            if diag1 != magic_sum or diag2 != magic_sum:
                return

            # コピーを保存
            results.append([row[:] for row in board])
            return

        # 次のマスの位置
        if c + 1 < n:
            next_row, next_col = r, c + 1
        else:
            next_row, next_col = r + 1, 0

        # 1からn*nの数字を繰り返し試す
        for val in range(1, n * n + 1):
            # 使用済みの数字はスキップ
            if used[val]:
                continue

            # 行・列・対角線の和が一列の和を超す場合スキップ
            if row_sum[r] + val > magic_sum:
                continue
            if col_sum[c] + val > magic_sum:
                continue
            if r == c and diag1 + val > magic_sum:
                continue
            if r + c == n - 1 and diag2 + val > magic_sum:
                continue

            # 値を配置
            board[r][c] = val
            used[val] = True

            # 和の更新
            row_sum[r] += val
            col_sum[c] += val
            if r == c:
                diag1 += val
            if r + c == n - 1:
                diag2 += val

            # 次のマスへ探索を続ける
            dfs(next_row, next_col)

            # 元に戻す
            board[r][c] = 0
            used[val] = False

            row_sum[r] -= val
            col_sum[c] -= val

            if r == c:
                diag1 -= val
            if r + c == n - 1:
                diag2 -= val

    # (0,0) から探索開始
    dfs(0, 0)
    return results


if __name__ == "__main__":
    n = int(input("n を入力してください: "))
    ans = magic_square(n)
    print(f"{n}次魔方陣の個数: {len(ans)}\n")

    for i, board in enumerate(ans, 1):
        print(f"{i}つ目")
        for row in board:
            print(row)
        print()
