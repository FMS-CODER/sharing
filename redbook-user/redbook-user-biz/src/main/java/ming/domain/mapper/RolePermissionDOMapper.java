package ming.domain.mapper;


import ming.domain.dataobject.RolePermissionDO;
import ming.domain.dataobject.RolePermissionDOExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RolePermissionDOMapper {
    long countByExample(RolePermissionDOExample example);

    int deleteByExample(RolePermissionDOExample example);

    int deleteByPrimaryKey(Long id);

    int insert(RolePermissionDO row);

    int insertSelective(RolePermissionDO row);

    List<RolePermissionDO> selectByExample(RolePermissionDOExample example);

    RolePermissionDO selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") RolePermissionDO row, @Param("example") RolePermissionDOExample example);

    int updateByExample(@Param("row") RolePermissionDO row, @Param("example") RolePermissionDOExample example);

    int updateByPrimaryKeySelective(RolePermissionDO row);

    int updateByPrimaryKey(RolePermissionDO row);

    List<RolePermissionDO> selectByRoleIds(List<Long> roleIds);
}