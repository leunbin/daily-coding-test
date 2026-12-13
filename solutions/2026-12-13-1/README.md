# 문제 제목

그리디 - 백업 전송 횟수 최소화

## 문제 이해

파일 N개를 원격 저장소로 전송. 파일의 크기가 주어지고 한 번에 최대 2개 파일만 전송 가능
한번에는 파일 크기 C가 최대. 파일을 전송하는 데 필요한 최소 전송 횟수

## 접근법

```
N : 전송할 파일 갯수
C : 한번에 전송 가능한 최대 파일 크기

TreeMap<Integer, Integer> files (파일 크기 오름차순)
int cnt = 0;

while(!files.isEmpty())
    int min = files.getFirst()
    int max = files.getLast();
    
    if((min+max) <= C)
        files.pollFirst()
        files.pollLast()
        cnt++
    else
        files.pollLast()
        cnt++

```

## 복잡도

- 시간 복잡도: O(N)
- 공간 복잡도: O(N)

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
