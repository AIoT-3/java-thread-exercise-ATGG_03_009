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

import com.nhnacademy.thread.CounterThread;

/**
 * 카운터 스레드를 실행하는 메인 애플리케이션 클래스
 */
public class App
{
    public static void main( String[] args )
    {
        // TODO #5 CounterThread 객체를 생성합니다.
        // 스레드 이름: "my-counter", 최대 카운트 값: 10
        CounterThread counterThread = new CounterThread("my-counter",10);

        // TODO #6 counterThread의 start() 메서드를 호출하여 스레드를 실행합니다.
        counterThread.start();

    }
}
