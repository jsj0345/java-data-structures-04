package programmers;

import java.util.Arrays;
import java.util.*;

class SkillTree {

  public int solution(String skill, String[] skill_trees) {
    int answer = 0;

    Set<String> skillTreeSet = new HashSet<>(); // 어차피 중복 안되니까 Set을 활용.

    for(int i = 0; i < skill_trees.length; i++) {
      skillTreeSet.add(skill_trees[i]);
      // 먼저 Set에다가 각 스킬들을 넣기
    }

    /*
    현재 코드의 문제점

    1. 중간에 배워야 할 선행 스킬을 건너뛰고 후행 스킬을 배우는 경우를 고려하지 못함.
       - 예: `skill = "CBD"`, `skill_tree = "CD"`
    2. 선행 스킬 순서에 해당하는 스킬을 하나도 배우지 않은 경우를 고려하지 못함.
       - 예: `skill = "CBD"`, `skill_tree = "XYZ"`

    추후 위 예외 케이스에 대한 판정 로직을 수정할 예정.
    */

    for(String skillTree : skillTreeSet) {

      int before_index = 0; // 예를 들어 skill에 "CBD"가 있다면 skillTreeSet을 순회하는 요소들의 C의 위치를 보관하기 위한 변수.
      int after_index = 0; // 그리고 CBD에서 B의 위치를 보관함. 이때, before_index와 after_index의 위치값을 비교하기 위해 보관.
      boolean canLearn = false; // 처음엔 false로

      for(int i = 0; i < skill.length(); i++) {

        if(i <= skill.length() - 2) { // (i, i + 1)번째까지만 비교해야하므로 조건을 걸어둠.
          String precedingSkill = skill.substring(i, i + 1); // CBD에서 차례대로 비교하기 위해 문자열을 하나씩만 추출.
          // System.out.println(precedingSkill); // 디버깅 용도

          if(skillTree.contains(precedingSkill) && skillTree.contains(skill.substring(0, 1))) { // 맨 처음은 비교할 인덱스가 없어서 조건에 i != 0을 추가.

            if(i == 0) {
              before_index = skillTree.indexOf(precedingSkill);
              continue;
            } else {
              after_index = skillTree.indexOf(precedingSkill);
            }

            if(before_index > after_index) { // 만약에 선행 스킬의 위치가 더 뒤에 있다면 올바르지 않은 스킬트리여서 false로 할당.
              break;
            }

            before_index = after_index;

          } //else {

            /*
            여기서 else를 추가한 이유는 다음과 같다.

            위에서 i <= skill.length() - 2 라는 조건이 있다.

            즉, skill이 CBD라면 C, B까지는 보겠다는 것이다.

            C, B가 선행 스킬이라 무조건 있어야한다. (스킬 트리에 없으면 안된다. - 문제 조건)
            */

           // canLearn = false;
           // break;
          // }

        } else {

          String precedingSkill = skill.substring(i);
          // System.out.println(precedingSkill);


          if(skillTree.contains(precedingSkill)) {

            after_index = skillTree.indexOf(precedingSkill);

            if(before_index > after_index) { // 만약에 선행 스킬의 위치가 더 뒤에 있다면 올바르지 않은 스킬트리여서 false로 할당.
              canLearn = false;
              break;
            } else if(skillTree.contains(skill.substring(0, 1))) {
              canLearn = true;
            }

            before_index = after_index;

          } else if(skillTree.contains(skill.substring(0, 1))) {
            canLearn = true;
            break;
          }


        }

      }

      if (canLearn) {
        System.out.println(skillTree);
        answer = answer + 1;
      }

    }

    return answer;
  }

  public static void main(String[] args) {

    SkillTree skillTree = new SkillTree();

    String skill = "CBD";
    String[] skill_trees = new String[]{"BACDE", "CBADF", "AECB", "BDA"};

    System.out.println(skillTree.solution(skill, skill_trees));

  }

}
