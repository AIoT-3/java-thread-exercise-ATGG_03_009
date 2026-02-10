/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2026. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy;

import com.nhnacademy.thread.Counter;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String[] args) throws InterruptedException {

        // TODO #6 현재 실행 중인 메인 스레드의 이름을 "my-thread"로 설정합니다.
        // 참고: 메인 스레드는 Thread.currentThread()로 접근할 수 있습니다.

        Thread main = Thread.currentThread();
        main.setName("my-thread");

        // TODO #7 Counter 객체를 생성하고, countMaxSize 값을 10으로 설정한 후 run 메서드를 호출합니다.
        Counter c1 = new Counter(10);
//        c1.run();

        Thread thread = new Thread(c1);
        thread.setName("counter thread");
        thread.start();
    }
}