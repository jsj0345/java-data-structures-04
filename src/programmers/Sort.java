package programmers;

import java.util.*;

class Sort {

  public String solution(int[] numbers) {
    String answer = "";

    Map<Integer, Integer> numberMap = new HashMap<>();

    /*
    만약에 어레이리스트를 이용한다면 중복되는 숫자가 몇개 인지를 파악하는데에만 시간이 너무 오래 걸림.

    근데 그렇다고 Set을 이용하면 데이터를 중복으로 넣지 못한다.

    일단 HashMap을 이용하여 어떤 숫자들이 있는지를 파악을 하고 getOrDefault 메서드를 사용하여 어떤 숫자가 몇개 있는지를
    파악한다.
    */

    for(int i = 0; i < numbers.length; i++) {

      numberMap.put(numbers[i], numberMap.getOrDefault(numbers[i], 0) + 1);

    }

    System.out.println(numberMap);

    Set<Integer> keySet = numberMap.keySet();

    while(!keySet.isEmpty()) {

      int max = 0; // 최댓값을 다시 초기화 한 후 아래 for문에서 할당.

      for(int key : keySet) {

      }

      // 최댓값을 뽑아내고 나서 answer에 문자열로 잇기.

    }



    return answer;
  }


  /*
  논리 1.

  가장 큰 수를 뽑아야 하기 때문에
  어떤 수 던지 간에 가장 큰 자리의 숫자는 1~9중 가장 큰 것을 넣어야함.

  그리고 숫자를 넣을 때 어쨌든 큰 수를 뽑아 내야 하므로

  30, 34, 68 같은 숫자가 있으면 이때는 십의자리 6과

  9, 5, 7 이 있으면 9를 비교해야함.

  즉 두 자리 수면 십의자리와 한 자리 수면 일의자리와 비교해야함.

  세자리 숫자도 마찬가지임. (백의 자리를 먼저 비교하고 그 다음에 십의 자리 , 그 다음 일의 자리.)

  => 원래는 이렇게 따지려고 했으나 로직이 너무 복잡해짐.

  논리 2.

  다음과 같이 생각을 바꿔보자.

  예를 들어서, 원소는 0이상 1000이하니까 처음에는 1000 그다음에는 100, 그다음은 10, 그다음은 1로 나눴을때의 몫과 나머지가

  한자리수로 남을 때 까지 나눈 다음에 몫, 나머지로 비교해서 따지기 (여전히 복잡함.)

  논리 3.

  예를 들어서, [9, 40, 748, 87, 92] 가 있다고 가정하자.

  한 자리 수 / 두 자리 수 / 세 자리 수 / 네 자리 수(이것은 1000 만 해당) 가 있다하면

  숫자 자리수가 낮은 숫자들을 먼저 맨 앞에 넣어야 함. 그리고 나서 다음 숫자는 무조건 한 자리 수든 두자리 수든 세자리 수든

  그 숫자의 가장 최대 자리의 숫자의 최대 값을 이어서 넣어야함.

  예를 들면 [9, 92, 87, 748, 40] 이라면

  9 -> 92 -> 87 -> 748 -> 40 이런식으로.

  */

  public static void main(String[] args) {

    Sort sort = new Sort();

    int[] numbers = new int[]{6, 10, 2};

    System.out.println(sort.solution(numbers));

  }

}
