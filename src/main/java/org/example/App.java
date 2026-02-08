package org.example;

import java.util.Scanner;

public class App {

// 18강부터 다시 시작

    private Scanner sc = new Scanner(System.in);
    private int lastId = 0;                                 // 명언 객체 개수

    private WiseSaying[] wiseSayings = new WiseSaying[10];
    private int lastWiseSayingIndex = -1;                   // 명언 배열 인덱스

    public void run() {

        System.out.println("== 명언 앱 ==");

        while (true) {

            System.out.print("명령) ");

            String cmd = sc.nextLine();

            if (cmd.equals("종료")) {
                return;
            } else if (cmd.equals("등록")) {
                actionWrite();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else if (cmd.startsWith("수정")) {
                actionModify(cmd);
            }
        }
    }

    private void actionModify(String cmd) {
        String strId = cmd.split("=")[1];
        int id = Integer.parseInt(strId);

        WiseSaying wiseSaying = findById(id);

        if (wiseSaying == null) {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }

        System.out.println("명언(기존) : " + wiseSaying.getContent());
        System.out.print("명언 : ");
        String content = sc.nextLine();

        System.out.println("작가(기존) : " +wiseSaying.getAuthor());
        System.out.print("작가 : ");
        String author = sc.nextLine();

        modify(wiseSaying, content, author);
    }

    private void modify(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);
    }

    private WiseSaying findById(int modifyTarget) {
        // modifyTarget : 수정할 객체 id 값  (객체가 갖고 있는 id값과 wiseSayings 배열의 인덱스 값은 다르다는 걸 유념하자)

        for (int i = 0; i <= lastWiseSayingIndex; i++) {
            WiseSaying foundedWiseSaying = wiseSayings[i];

            if (foundedWiseSaying.getId() == modifyTarget) {
                return wiseSayings[i];
            }
        }

        return null;
    }

    private void actionDelete(String cmd){

        String idStr = cmd.split("=")[1];
        int id = Integer.parseInt(idStr);

        boolean rst = delete(id);

        if (!rst) {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }

        System.out.printf("%d번 명언이 삭제되었습니다.\n", id);
    }

    private boolean delete(int deleteTarget) {
        //int deleteTarget: delete할 타겟의 id 값
        int foundIndex = -1;

        for (int i = 0; i <= lastWiseSayingIndex; i++) {
            WiseSaying foundedWiseSaying = wiseSayings[i];

            if (foundedWiseSaying.getId() == deleteTarget) {
                foundIndex = i;
            }
        }

        if (foundIndex == -1) return false;

        for (int i = foundIndex; i < lastWiseSayingIndex; i++) {
            wiseSayings[i] = wiseSayings[i + 1];
        }
        lastWiseSayingIndex--;

        return true;
    }

    private void actionList() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("------------------------");

        // ver List
//        List<WiseSaying> wiseSayingList =  findList();
//
//        for (WiseSaying wiseSaying : wiseSayingList) {
//            System.out.printf("%d / %s / %s\n", wiseSaying.id, wiseSaying.author, wiseSaying.content);
//        }

        // ver array
        WiseSaying[] foundedWiseSayings = findList();

        for (WiseSaying foundedWiseSaying : foundedWiseSayings) {
            System.out.printf("%d / %s / %s\n", foundedWiseSaying.getId(), foundedWiseSaying.getAuthor(), foundedWiseSaying.getContent());
        }
    }

    // ver List
//    private List<WiseSaying> findList() {
//        List<WiseSaying> wiseSayingList = new ArrayList<>();
//
//        for (int i = lastWiseSayingIndex; i >= 0; i--) {
//            WiseSaying foundedWiseSaying = wiseSayings[i];
//
//            wiseSayingList.add(foundedWiseSaying);
//        }
//        return wiseSayingList;
//    }

    // ver array
    private WiseSaying[] findList() {
        WiseSaying[] foundedWiseSayings = new WiseSaying[lastWiseSayingIndex + 1];
        int foundedWiseSayingIndex = -1;

        for (int i = lastWiseSayingIndex; i >= 0; i--) {
            foundedWiseSayings[++foundedWiseSayingIndex] = wiseSayings[i];
        }
        return foundedWiseSayings;
    }

    private void actionWrite(){
        System.out.print("명언 : ");
        String content = sc.nextLine();

        System.out.print("작가 : ");
        String author = sc.nextLine();

        write(content, author);

        System.out.printf("%d번 명언이 등록되었습니다.\n", lastId);
    }

    private void write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(++lastId, author, content);

        wiseSayings[++lastWiseSayingIndex] = wiseSaying;
    }
}
