package com.yu.takeout.common.listener;

import com.yu.takeout.common.entity.BaseEntity;
import com.mybatisflex.annotation.InsertListener;
import com.mybatisflex.annotation.UpdateListener;

import java.time.LocalDateTime;

public class CreateOrUpdateListener implements InsertListener, UpdateListener {
    @Override
    public void onInsert(Object entity) {
        if (entity instanceof BaseEntity e) {
//            Long uid = UserContext.getUserId(); // 你的ThreadLocal/JWT
//            e.setCreateUser(uid);
            e.setCreateTime(LocalDateTime.now());
            e.setUpdateTime(LocalDateTime.now());
        }

    }

    @Override
    public void onUpdate(Object entity) {
        if (entity instanceof BaseEntity e) {
//            e.setUpdateUser(UserContext.getUserId());
            e.setUpdateTime(LocalDateTime.now());
        }
    }
}
