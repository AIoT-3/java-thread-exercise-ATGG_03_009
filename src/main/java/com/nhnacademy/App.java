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

import com.nhnacademy.thread.AlertDaemon;
import com.nhnacademy.thread.Counter;

/**
 * 데몬 스레드와 일반 스레드를 활용한 애플리케이션 메인 클래스
 */
public class App {
    public static void main(String[] args) {
        // TODO #5 - AlertDaemon 스레드 객체를 생성하고 start() 메서드를 호출하여 실행합니다.
        AlertDaemon alertDaemon = new AlertDaemon();
        alertDaemon.start();

        Thread.currentThread().setName("my-thread");
        Counter counter = new Counter(10);
//        counter.run();
        Thread thread = new Thread(counter);
        thread.setName("counter thread");
        thread.start();
    }
}