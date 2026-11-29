# 문제 제목

백트래킹 - 충돌 없는 점검 순서

## 문제 이해

서버 N대 점검하기 (1 ~ N)
연속하면 안되는 서버 쌍

## 접근법

```
count = 0
visited[1..N] = 모두 false
blocked = N × N 배열, 모두 false

각 금지 쌍 (a, b)에 대해:
    blocked[a][b] = true
    blocked[b][a] = true

함수 backtrack(depth, last):
    만약 depth == N:
        count += 1
        반환

    next를 1부터 N까지 순회:
        만약 visited[next]:
            건너뛰기
        만약 depth > 0 그리고 blocked[last][next]:
            건너뛰기

        visited[next] = true
        backtrack(depth + 1, next)
        visited[next] = false

backtrack(0, 0)
count 출력
```

## 복잡도

- 시간 복잡도: O(N × N!)
- 공간 복잡도: O(N²)

## 구현

`Main.java`에 풀이를 작성합니다.

## 테스트

- [ ] 예제 입력
- [ ] 최소 입력
- [ ] 최대 입력 또는 오버플로
- [ ] 중복·도달 불가 등 문제별 경계값

## 회고

- 막힌 부분:
- 틀린 이유:
- 흔한 구현 실수:
- 다시 풀 때 기억할 점:
