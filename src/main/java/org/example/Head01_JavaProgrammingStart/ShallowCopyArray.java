package org.example.Head01_JavaProgrammingStart;

public class ShallowCopyArray {

    public static void main(String[] args) {
        int[] original = {1, 2, 3};
        int[] copy = original; // 앝은 복사. original 배열값을 copy로 복사
        copy[0] = 100; // copy 값 수정
        System.out.println(original[0]); // 100. 참조형이기 때문에 한 쪽 배열을 수정하면 다른 쪽에도 영향을 줌
    }
}
