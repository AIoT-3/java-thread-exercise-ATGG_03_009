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

import com.nhnacademy.thread.CounterHandler;

/**
 * Runnable 인터페이스를 구현한 CounterHandler를 실행하는 메인 애플리케이션 클래스
 */
public class App
{
    public static void main(String[] args)
    {
        // TODO #4 CounterHandler 객체를 생성합니다. 최대 카운트 값(countMaxSize)을 10으로 설정합니다.
        CounterHandler counterHandler = new CounterHandler(10);

        // TODO #5 Thread 객체 생성 시 counterHandler 객체를 생성자 매개변수로 전달합니다.
        Thread thread = new Thread((Runnable)counterHandler);

        // TODO #6 생성된 thread의 이름을 "my-counter"로 설정합니다.
        thread.setName("my-counter");

        // TODO #7 thread의 start() 메서드를 호출하여 스레드를 실행합니다.
        thread.start();
    }
}