package programmers;

import java.util.*;

/*
프로그래머스 레벨 2.

롤케이크 자르기 문제.

시간복잡도를 얼마나 줄일 수 있는지? 에 대한 고민을 해보자.
*/

class RollCake {

  public int solution(int[] topping) {
    int answer = 0; // 철수와 동생이 공평하게 토핑을 나눌 수 있는 경우의 수를 담은 변수.

    Set<Integer> toppings1 = new HashSet<>(); // 철수의 롤케이크 토핑 종류
    Map<Integer, Integer> toppings2 = new HashMap<>(); // 동생의 롤케이크 토핑 종류 및 개수.

    for(int i = 0; i <= topping.length - 2; i++) {

      /*
      토핑 배열의 마지막 인덱스는 topping.length - 1임.
      근데 철수와 동생이 나눠 먹어야 하니 토핑의 길이 - 2번째까지만 잘라야함.
      그래야 0 ~ 토핑의 길이 - 2 / 토핑의 길이 - 1 번째까지 나눠짐.
      */
      toppings1.add(topping[i]); // 먼저 해당 인덱스 번째를 담아야함.

      if(i == 0) { // 일단 여기서는 철수는 0번째, 동생은 1번째 이후로 모든 토핑을 다 넣음.
        for(int j = i + 1; j < topping.length; j++) {
          toppings2.put(topping[j], toppings2.getOrDefault(topping[j], 0) + 1); // 0번째까진 형이 담고 i + 1 번째까진 동생이 담으면 된다.

          /*
          위처럼 코드를 작성하면 계속 동생의 토핑은 누적되어서 쌓임.

          그런데 왜 HashMap을 썼을까? HashSet을 써도 되는거 아닌가?

          답은 다음과 같다.

          {1, 2, 1, 3, 1, 4, 1, 2} 만약에 이렇게 있다고 가정을 하면

          먼저 0번째인 1을 철수가 갖고 {2, 1, 3, 1, 4, 1, 2}는 동생이 갖게 된다.

          이제 철수가 먹을 수 있는 토핑의 수는 점점 쌓일 것이다.

          {1, 2} (철수) / {1, 3, 1, 4, 1, 2} (동생)

          HashSet은 중복된 토핑의 개수를 관리할 수 없다.
          따라서 2가 여러 개 남아 있더라도 remove(2)를 호출하면
          2라는 토핑 종류 자체가 삭제된다.

          HashMap의 getOrDefault를 활용하여 토핑별 개수를 저장한다.

          이후 해당 토핑의 개수를 1씩 차감할 수 있다.
          */
        }
      } else {

        if(toppings2.get(topping[i]) >= 2) {
          /*
          {1, 2} (철수) / {1, 3, 1, 4, 1, 2} (동생)

          원래 동생은 {2, 1, 3, 1, 4, 1, 2} 이런 토핑들을 가지고 있었는데 앞, 뒤에 2라는 토핑이 있으므로 총 2개가 있었다.
          그런데 2는 1개만 없어지니까 2라는 토핑이 아예 없어진 것이 아니다.
          따라서, 2개 이상 일 때 1개만 차감한다.
          */
          toppings2.put(topping[i], toppings2.get(topping[i]) - 1);
        } else {
          // 토핑이 1개만 남아 있다면 해당 Key를 삭제한다.
          toppings2.remove(topping[i]);
        }

      }


      if(toppings1.size() == toppings2.size()) { // 서로 같은 종류의 토핑을 갖는다면
        answer = answer + 1;
      }

    }

    return answer;
  }

  public static void main(String[] args) {

    RollCake rollCake = new RollCake();

    int[] topping = new int[]{1, 2, 1, 3, 1, 4, 1, 2};

    System.out.println(rollCake.solution(topping));

  }


}
