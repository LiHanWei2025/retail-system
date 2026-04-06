package com.xinxuan.retail.member.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.member.entity.Member;
import com.xinxuan.retail.member.service.MemberService;
import com.xinxuan.retail.member.mapper.MemberMapper;
import org.springframework.stereotype.Service;

/**
* @author 16102
* @description 针对表【member(会员表)】的数据库操作Service实现
* @createDate 2026-03-30 19:40:37
*/
@Service
public class MemberServiceImpl extends ServiceImpl<MemberMapper, Member>
    implements MemberService{

}




