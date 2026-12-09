package programmers;

import java.util.*;

/*
프로그래머스 레벨 2 문제

연속 부분 수열의 합의 개수 계산하기(원형 수열 문제)

입출력 예시

elements	result
[7,9,1,1,4]	18

입출력 예 #1
길이가 1인 연속 부분 수열로부터 [1, 4, 7, 9] 네 가지의 합이 나올 수 있습니다.
길이가 2인 연속 부분 수열로부터 [2, 5, 10, 11, 16] 다섯 가지의 합이 나올 수 있습니다.
길이가 3인 연속 부분 수열로부터 [6, 11, 12, 17, 20] 다섯 가지의 합이 나올 수 있습니다.
길이가 4인 연속 부분 수열로부터 [13, 15, 18, 21] 네 가지의 합이 나올 수 있습니다.
길이가 5인 연속 부분 수열로부터 [22] 한 가지의 합이 나올 수 있습니다.
이들 중 중복되는 값을 제외하면 다음과 같은 18가지의 수들을 얻습니다.
[1, 2, 4, 5, 6, 7, 9, 10, 11, 12, 13, 15, 16, 17, 18, 20, 21, 22]
*/

/*
코드를 이해하려면 그림을 봐야해서
problem 폴더 안에 그림을 첨부했다.
*/

/*
연속 부분 수열의 규칙을 시각적으로 분석한 이미지
참고 경로: images/sequence-pattern.png
*/

class Sequence {

  public int solution(int[] elements) {
    int answer = 0;

    Set<Integer> sumSet = new HashSet<>(); // 연속 부분 수열의 합 중 중복되는 값을 제외하기 위해 Set을 활용한다.

    for(int i = 0; i < elements.length; i++) { // i번째를 기준으로 순회해야 한다.
      int sum = 0; // 연속 부분 수열의 합.
      int reverse = 0;
      /*
      i번째 인덱스를 기준으로 원소의 값을 계속 더해서 sum에 누적시키고 Set에 추가한다.
      원형 수열이므로 배열의 마지막 인덱스를 넘어가면 처음부터 다시 순회해야 한다.
      이를 처리하기 위해 reverse를 0으로 초기화한다.
      */

      for(int j = 0; j < elements.length; j++) {

        /*
        i를 시작 인덱스로 지정하고 j를 증가시키면서
        길이가 1부터 elements.length까지인 연속 부분 수열의 합을 구한다.
        */

        if((i + j) <= elements.length - 1) { // i + j가 배열의 마지막 인덱스를 초과하지 않으면 해당 원소의 값을 더한다.
          sum = sum + elements[i + j];
        } else if((i + j) > elements.length - 1) { // 만약에 마지막 인덱스보다 더 큰 값이라면?

          sum = sum + elements[reverse]; // 배열의 처음부터 다시 순회하면서 원소의 값을 sum에 누적한다.
          reverse = reverse + 1; // 계속 순회해야 하니까 reverse에 1을 더해야 한다.

        }

        sumSet.add(sum); // 연속 부분 수열의 합 결과를 넣는다. (중복 X)

      }

    }

    answer = sumSet.size(); // 중복을 제외한 연속 부분 수열의 합의 개수를 구한다.

    return answer;
  }

  public static void main(String[] args) {

    Sequence sequence = new Sequence();

    int[] elements = new int[]{7, 9, 1, 1, 4};

    System.out.println(sequence.solution(elements));

  }

}
