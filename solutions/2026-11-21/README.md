# 문제 제목

BFS·DFS - 장애 전파 완료 시간

## 문제 이해
서버 n대, 양방향 m개, 서버 장애 k대
장애 발생한 서버와 직접 연결된 서버까지만 장애가 전파
모든 서버가 장애가 발생하는 최소 시간


## 접근법
```
boolean[] distance
arraylist[] node
queue

while(!queue empty)
    current = queue.poll

    for(next : nodes[current])
        if(distance[next] != -1)
            continue
        distance[next] = distance[current] + 1
        maxtTime = max(maxTime, distance[next])
        brokeCount++
        
        queue.offer(next)

if(brokeCount == n)
    sout(maxTime)
else
    sout(-1)
```    
## 복잡도

- 시간 복잡도: O(N + M)
- 공간 복잡도: O(N + M)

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
