package com.xinxuan.retail.message.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.message.entity.MessageInbox;
import com.xinxuan.retail.message.service.MessageInboxService;
import com.xinxuan.retail.message.mapper.MessageInboxMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【message_inbox(站内信收件箱表)】的数据库操作Service实现
* @createDate 2026-03-30 19:40:23
*/
@Service
public class MessageInboxServiceImpl extends ServiceImpl<MessageInboxMapper, MessageInbox>
    implements MessageInboxService{

}




