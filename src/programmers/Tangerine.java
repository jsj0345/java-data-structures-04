package programmers;

import java.util.*;

/*
귤 고르기
*/

class Tangerine {

  public int solution(int k, int[] tangerine) {
    int answer = 0; // 상자에 담아야 하는 귤의 최소 크기 종류 수.

    Map<Integer, Integer> sizeMap = new HashMap<>();

    for(int i = 0; i < tangerine.length; i++) {

      /*
      귤 크기에 따라 몇개가 있는지를 조사해야 한다.

      Set은 중복을 허용하지 않기 때문에 개수 파악을 못한다.
      ArrayList는 파악은 할 수 있을지라도 매번 순회해서 찾아야해서 까다롭다.

      HashMap에 있는 getOrDefault 메서드를 활용하여 귤의 개수를 파악해본다.
      key는 중복이 안되지만 개수를 쌓기에는 좋다.
      */

      sizeMap.put(tangerine[i], sizeMap.getOrDefault(tangerine[i], 0) + 1);

    }

    // 최댓값을 찾는다. 귤의 종류(크기 종류)를 최소화하여 담아야 한다.
    int maxCount = Collections.max(sizeMap.values());

    // key들을 모음. key와 한 쌍인 value를 찾기 위함.
    Set<Integer> keySet = sizeMap.keySet();

    while(k > 0) { // 상자에 담을 수 있는 귤의 개수가 0개 보다 많을때만 반복문 실행.

      for(int key : keySet) {
        if(maxCount == sizeMap.get(key) && k > 0) { // 상자에 담을 귤들의 종류가 최소화 되어야함.
          // 그러므로 가장 많은 양을 보유한 귤부터 넣어야함.
          k = k - sizeMap.get(key); // 선택한 크기의 귤 개수만큼 남은 목표 개수를 감소시킨다.
          sizeMap.put(key, sizeMap.get(key) - maxCount); // 이미 선택한 크기의 귤이 다시 선택되지 않도록 개수를 0으로 변경한다.
          answer = answer + 1; // 종류의 수를 카운트.
        } else if(k == 0) { // 더 이상 담을 게 없으면 바로 리턴.
          return answer;
        }
      }

      maxCount = Collections.max(sizeMap.values()); // 아직 선택하지 않은 귤의 크기 중 가장 많은 개수를 다시 구한다.

      /*
      개수가 많은 크기의 귤부터 선택함으로써
      상자에 담아야 하는 귤의 크기 종류 수를 최소화할 수 있다.
      */


    }



    return answer;
  }

  public static void main(String[] args) {

    Tangerine tangerine1 = new Tangerine();

    int k = 6; // 상자에 넣어야 하는 귤의 개수
    int[] tangerine = new int[]{1, 3, 2, 5, 4, 5, 2, 3}; // 크기에 따라 다른 귤들 모음.

    System.out.println(tangerine1.solution(k,tangerine));

    k = 4;
    System.out.println(tangerine1.solution(k, tangerine));

    k = 2;
    tangerine = new int[]{1, 1, 1, 1, 2, 2, 2, 3};
    System.out.println(tangerine1.solution(k, tangerine));

  }

}
