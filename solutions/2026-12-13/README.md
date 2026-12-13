# 문제 제목

힙 - 배치 작업 서버 최소 대수

## 문제 이해
N개 배치 작업 - 시작 시간 & 종료 시각
서버 한대 : 하나의 작업만 가능 
종료되는 시각 = 다른 작업 시작되는 시각 -> 이어서 작업 기능

필요한 최소한의 서버 수

## 접근법

```
N : 작업 수
Queue<Tasks> : 시작 시간 오름차순 정렬
list<Integer> servers (서버의 작업이 끝나는 시간)

init = queue.poll()
servers.add(init.end)

while(!queue.isEmpty())
    now = queue.poll()
    
    for(server : servers)
        if(server > now.start)
            continue;
        else {
            server = now.end
            break;
        }
    
    servers.add(now.end)
```

## 복잡도

- 시간 복잡도: O(N * M)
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
