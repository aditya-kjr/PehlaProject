package com.company;

import com.company.solutions.leetcode.ListNode;
import com.company.solutions.leetcode.ProblemTwoAddTwoNumbers;

import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
	// write your code here

        ProblemTwoAddTwoNumbers problemTwoAddTwoNumbers = new ProblemTwoAddTwoNumbers();
        ListNode firstNodeL1 = new ListNode();
        ListNode secondNodeL1 = new ListNode();

        ListNode firstNodeL2 = new ListNode();
        ListNode secondNodeL2 = new ListNode();
        for(int i= 1 ;i <=5; i++) {

            if (i == 1) {
                firstNodeL1.setVal(9);

            } else {
//                secondNodeL1 = new ListNode();
//                secondNodeL1.setVal(i);
//                secondNodeL1.setNext(firstNodeL1);
//                firstNodeL1 = secondNodeL1;
            }
        }

        for(int i= 1 ;i <=10; i++) {

            if (i == 10) {
                firstNodeL2.setVal(1);
            } else {
                secondNodeL2 = new ListNode();
                secondNodeL2.setVal(9);
                secondNodeL2.setNext(firstNodeL2);
                firstNodeL2 = secondNodeL2;
            }
        }

        logger.info("Generated two List Node");

        printListNode(secondNodeL1);

        logger.info("print Second List node");
        printListNode(secondNodeL2);

        logger.info("=====Invoking Problem Solution Method=====");
        ListNode result = problemTwoAddTwoNumbers.addTwoNumbers(firstNodeL1, secondNodeL2);

        logger.info("print Result List node");
        printListNode(result);

    }


    private static void printListNode(ListNode listNode){

        do{
            int value  = listNode.getVal();
            logger.info("node value is" + value + " and next is: " + listNode.getNext());
            listNode = listNode.getNext();
        } while (listNode != null);
    }
}
