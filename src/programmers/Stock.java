package programmers;

import java.util.*;

/*
Lv2. 프로그래머스 주식 가격 문제

링크 : https://school.programmers.co.kr/learn/courses/30/lessons/42584
*/

class Stock {

  public int[] solution(int[] prices) {
    int[] answer = new int[prices.length];  // 주식가격이 떨어지지 않은 기간을 담기 위한 배열.

    List<Integer> stockChange = new ArrayList<>(); // 	각 주식가격의 유지 기간을 저장하기 위한 리스트.

    for(int i = 0; i < prices.length; i++) { // 먼저 0번째부터 차례대로 순회.

      int stock1 = prices[i]; // i번째 값을 담기.

      stockChange.add(i, 0); // 처음에는 언제까지 유지하는지를 모르므로 일단 0으로 세팅.

      for(int j = i + 1; j < prices.length; j++) { // 현재 인덱스 이후의 주식가격을 비교.

        if(stock1 > prices[j]) {  // 현재 기준 가격보다 낮은 가격이 나타나면.
          stockChange.set(i, stockChange.get(i) + 1); // 일단 시간은 카운트 하고 이제 더이상 비교할 필요가 없다. 그래서 탈출한다.
          break;
        } else {
          stockChange.set(i, stockChange.get(i) + 1); // 기준 가격보다 크거나 같으면 유지 시간을 증가시킴.
        }

      }

    }

    // System.out.println(stockChange); // 디버깅 용도

    for(int i = 0; i < stockChange.size(); i++) {
      answer[i] = stockChange.get(i);
    }

    return answer;
  }

  public static void main(String[] args) {

    Stock stock = new Stock();

    int[] prices = new int[]{1, 2, 3, 2, 3};

    System.out.println(Arrays.toString(stock.solution(prices)));

  }

}
