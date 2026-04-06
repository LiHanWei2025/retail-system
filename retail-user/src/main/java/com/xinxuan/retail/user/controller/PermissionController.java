package com.xinxuan.retail.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xinxuan.retail.common.exception.BusinessException;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.common.result.ResultCode;
import com.xinxuan.retail.user.entity.SysPermission;
import com.xinxuan.retail.user.dto.PermissionSaveRequest;
import com.xinxuan.retail.user.service.SysPermissionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Api(tags = "权限管理")
@RestController
@RequestMapping("/user/permission")
@RequiredArgsConstructor
public class PermissionController {

    private final SysPermissionService sysPermissionService;

    @ApiOperation("查询权限树")
    @GetMapping("/tree")
    public Result<List<SysPermission>> tree() {
        List<SysPermission> all = sysPermissionService.list();
        return Result.success(buildTree(all, 0L));
    }

	@ApiOperation("新增或修改权限")
	@PostMapping("/saveOrUpdate")
	public Result<?> saveOrUpdate(@RequestBody PermissionSaveRequest request) {
		// 验证必填字段
		String permName = request.getResolvedName();
		String permCode = request.getResolvedCode();
		
		if (!StringUtils.hasText(permName)) {
			throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "权限名称不能为空");
		}
		if (!StringUtils.hasText(permCode)) {
			throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "权限编码不能为空");
		}
		
		SysPermission permission = new SysPermission();
		permission.setId(request.getId());
		permission.setParentId(request.getParentId() == null ? 0L : request.getParentId());
		permission.setPermName(permName);
		permission.setPermCode(permCode);
		permission.setType(request.getType());
		permission.setPath(request.getPath());
		permission.setSort(request.getSort());

		sysPermissionService.saveOrUpdate(permission);
		return Result.success();
	}

    @ApiOperation("删除权限")
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        long count = sysPermissionService.count(new LambdaQueryWrapper<SysPermission>()
                .eq(SysPermission::getParentId, id));
        if (count > 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),
                    "该权限下还有子权限，不能删除");
        }
        sysPermissionService.removeById(id);
        return Result.success();
    }

    // 组装树形结构
    private List<SysPermission> buildTree(List<SysPermission> all, Long parentId) {
        List<SysPermission> children = all.stream()
                .filter(p -> p.getParentId().equals(parentId))
                .collect(Collectors.toList());
        children.forEach(p -> p.setChildren(buildTree(all, p.getId())));
        return children;
    }
}