package programmers;

import java.util.*;

/*
공백 문자에 대한 처리는 어떻게 해야할까?
연속적으로 나오는 경우를 고려해야 한다.
*/
class JadenCase {

  public String solution(String s) {
    String answer = ""; // 정답을 담기 위한 변수
    String conversionStr = ""; // 변환한 문자열

    // List<String> stringList = new ArrayList<>();

    String[] s1 = s.split(" "); // 공백을 두고 문자열들 분리.

    for(int i = 0; i < s1.length; i++) {
      String subStr = s1[i].substring(0, 1); // 0번째 문자열 추출.
      String subStr2 = s1[i].substring(1); // 0번째 문자열의 인덱스 1번부터 끝번호까지 추출.

      try {
        int parsingNumber = Integer.parseInt(subStr); // 첫 번째 문자를 정수로 변환하며, 변환할 수 없는 경우 예외 발생.
        conversionStr = String.valueOf(parsingNumber)  + subStr2.toLowerCase(); // 숫자 + 나머지 문자열 소문자로
      } catch (Exception e) {
        // 정상적으로 변환하지 못한다면
        conversionStr = subStr.toUpperCase() + subStr2.toLowerCase(); // 인덱스 0번 문자열은 대문자, 나머지는 소문자
      }


      // stringList.add(conversionStr);
      if(i <= s1.length - 2) {
        answer = answer + conversionStr + " "; // 마지막 인덱스 - 1 번째 까지는 " "를 붙여서 공백 두기.
      } else if(i == s1.length - 1) {
        answer = answer + conversionStr; // 마지막 인덱스는 그냥 합치기
      }

      // System.out.println(conversionStr); // 디버깅 용도
    }

    return answer;
  }

  public static void main(String[] args) {

    JadenCase jadenCase = new JadenCase();

    String s = "3people unFollowed me";

    System.out.println(jadenCase.solution(s));

    s = "for the last week";
    System.out.println(jadenCase.solution(s));
  }

}
