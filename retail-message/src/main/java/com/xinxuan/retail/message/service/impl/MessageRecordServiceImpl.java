package com.xinxuan.retail.message.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.message.entity.MessageRecord;
import com.xinxuan.retail.message.service.MessageRecordService;
import com.xinxuan.retail.message.mapper.MessageRecordMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【message_record(消息发送记录表)】的数据库操作Service实现
* @createDate 2026-03-30 19:40:23
*/
@Service
public class MessageRecordServiceImpl extends ServiceImpl<MessageRecordMapper, MessageRecord>
    implements MessageRecordService{

}




