package com.company.solutions.leetcode;

import com.company.Main;

import java.util.logging.Logger;

public class ProblemTwoAddTwoNumbers {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {


        long result = 0;
        long firstNumber = 0;
        long secondNumber = 0;
        long multiplier = 1;

        if (l1 == null || l2 == null) {
            return null;
        } else {

            firstNumber = generateNumberFromNodeList(l1);
            secondNumber = generateNumberFromNodeList(l2);
            result = firstNumber + secondNumber;

            logger.info("first Number :" + firstNumber);
            logger.info("second Number :" + secondNumber);
            logger.info("Result Number :" + result);

            ListNode listNode = generateListNodeFromNumber(result);
            return listNode;

        }

    }

    private ListNode generateListNodeFromNumber(long number){
        logger.info("====START generateListNodeFromNumber====");

        long count = 0;

        ListNode first = new ListNode();
        ListNode firstFinal = first;
        ListNode second = new ListNode();

        while (number > 0) {
            int digit = (int)number % 10;
            number = number / 10;

            if (count == 0) {
                first.val = digit;
            } else {
                second = new ListNode();
                second.val = digit;
                first.next = second;
                first = second;

            }
            count++;
        }



        logger.info("====END generateListNodeFromNumber====");

        return firstFinal;
    }

    private long generateNumberFromNodeList(ListNode listNode){

        logger.info("====START generateNumberFromNodeList====");


        long number = 0;
        long multiplier = 1;

        do {
            long nodeValue = listNode.val;
            number = number + (nodeValue * multiplier);
            multiplier = multiplier * 10;
            listNode = listNode.next;
        } while (listNode != null);

        logger.info("====END generateNumberFromNodeList====");
        return number;



    }

}
