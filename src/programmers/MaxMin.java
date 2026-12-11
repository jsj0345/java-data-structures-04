package programmers;

import java.util.*;

/*
프로그래머스 레벨2.

최댓값과 최솟값
*/

class MaxMin {

  public String solution(String s) {

    String answer = "";

    String[] s_split = s.split(" "); // " "을 구분자로 나누기.

    List<Integer> list = new ArrayList<>();

    // Collections 클래스의 min(), max() 메서드를 활용하여
    // 최댓값과 최솟값을 구하기 위해 ArrayList를 사용한다.

    /*
    Set을 써도 상관없다.
    어차피 s에 "-1 -1" 이 있어도 set에는 -1만 담기기 때문에 최대 최소 -1 -1로 표현할 수 있기 때문임.
    */

    for(String s1 : s_split) {
      list.add(Integer.valueOf(s1)); // Integer 형으로 변환한 다음에 넣기.
    }

    int min = Collections.min(list); // 최솟값 구하기.

    int max = Collections.max(list); // 최댓값 구하기.

    answer = answer + min + " " + max;

    return answer;

  }

  public static void main(String[] args) {

    MaxMin maxMin = new MaxMin();

    String s = "1 2 3 4";

    System.out.println(maxMin.solution(s));

    s = "-1 -2 -3 -4";

    System.out.println(maxMin.solution(s));

    s = "-1 -1";

    System.out.println(maxMin.solution(s));

  }


}
