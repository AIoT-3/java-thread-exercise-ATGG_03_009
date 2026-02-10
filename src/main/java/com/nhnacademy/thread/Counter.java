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

package com.nhnacademy.thread;

import lombok.extern.slf4j.Slf4j;

/**
 * 지정된 최대값까지 카운트를 증가시키는 카운터 클래스
 */
@Slf4j
public class Counter implements  Runnable{
    private final long countMaxSize;
    private long count;

    public Counter(long countMaxSize) {

        if (countMaxSize <= 0) {
            throw new IllegalArgumentException();
        }

        this.countMaxSize = countMaxSize;
        this.count = 0L;
    }
    @Override
    public void run() {
        do {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            count++;
            log.debug("name:{}, count:{}", Thread.currentThread().getName(), count);
        } while (count < countMaxSize);
    }
}
