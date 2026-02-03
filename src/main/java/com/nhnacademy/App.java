/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class App {
    //여러 스레드 공유하는 자원 객체 2개
    //synchronized()형태로 락의 기준이 되는 객체
    private static final Object resource1 = new Object();
    private static final Object resource2 = new Object();

    public static void main(String[] args) {

        // TODO#1 Thread-1 가 resource1의 접근 권한을 획득하기 위해 대기 합니다.
        //resource1에 대한 락을 얻으려고 시도해도 이미 다른 스레드가 resource1을 잡고 있다면 대기 상태로 들어감
        Thread thread1 = new Thread(() -> {
            synchronized (resource1) {
                log.debug("{}: locked resource 1", Thread.currentThread().getName());

                try {
                    //락을 잡은 채로 1초 동안대기 이동안 다른 스레드는 resource1을 사용할 수 없음
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }
            }
            //synchronized 블록을 벗어나면 resource1 락 반납
        });
        thread1.setName("Thread-1");

        // TODO#2 Thread-2 가 resource1의 접근 권한을 획득한 상태에서 resource2의 접근 권한을 대기하고 있습니다.
        //resource1을 먼저 획득
        //그 상대에서 resource2를 추가로 획득하려고 시도
        //resource2가 이미 다른 스레드(Thread-3)에 의해 점유되어 있다면 resource1을 잡은채 resource2를 기다리는 상태가 됨
        Thread thread2 = new Thread(() -> {
            synchronized (resource1) { // resource1을 먼저 잠금
                //resource1락을 획득한 상태
                log.debug("{}: locked resource 1", Thread.currentThread().getName());

                try {
                    //일부러 지연을 줘서
                    //Thread-3이 resource2를 먼저 잡게 유도
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }

                synchronized (resource2) {
                    log.debug("{}: locked resource 2", Thread.currentThread().getName());
                }
                //resource2 락 반납
            }
            //resource1 락 반납
        });
        thread2.setName("Thread-2");

        // TODO#3 Thread-3 가 resource2의 접근 권한을 획득합니다.
        //resource2를 먼저 획득
        //무한 루프에 들어가며 resource2를 계속 점유
        //사실상 resource2를 절대 반납하지 않는상태
        Thread thread3 = new Thread(() -> {
            synchronized (resource2) { // resource2을 먼저 잠금
                log.debug("{}: locked resource 2", Thread.currentThread().getName());

                try {
                    while (true) {
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    log.debug(e.getMessage());
                }
            }
            // 사실상 실행되지 않음 (무한 루프)
        });
        thread3.setName("Thread-3");

        /*
        Thread-3 -> resource2 먼저 점유
        Thread-2 -> resource1점유 후 resource2 대기
        Thread-1 -> resource1 대기

        결과
        Thread-3 -> resource2 점유
        Thread-2 -> resource1 점유 + resource2 대기
        Thread-1 -> resource1 대기
         */
        try {
            thread3.start();
            Thread.sleep(1000);
            thread2.start();
            Thread.sleep(1000);
            thread1.start();
        } catch (InterruptedException e) {
            log.debug(e.getMessage());
        }
    }

}
