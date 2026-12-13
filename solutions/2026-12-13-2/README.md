# 문제 제목

이진 탐색

## 문제 이해

워커 : 같은 종류의 요청을 처리 / 워커 K개
하나의 요청은 하나의 워커에서만 처리

## 접근법

```
K : 워커 수
M : 처리해야 하는 요청 수
times : 각 워커가 요청 1개를 처리하는 데 걸리는 시간

left = 0
right = min(times) * M //가장 빠른 워커가 혼자 처리하는 시간(최악의 시간)

while(left < right):
    mid = left + (right - left) / 2
    count = 0
    
    for(time : times):
        count += mid / time
        
        if(count >= M):
            break
    
    if(count >= M):
        rignt = mid
    else:
        left = mid + 1
```

## 복잡도

- 시간 복잡도: O(K + K log(U + 1))
- 공간 복잡도: O(K)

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
