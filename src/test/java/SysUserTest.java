import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bookreader.BookReaderApplication;
import com.bookreader.entity.SysUser;
import com.bookreader.mapper.SysUserMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = BookReaderApplication.class)
public class SysUserTest {

    @Resource
    private SysUserMapper sysUserMapper;


    @Test
    public void test() {
        SysUser sysUser = sysUserMapper.selectById(1000);
        System.out.println(sysUser == null);
        System.out.println(JSONObject.toJSONString(sysUser));
    }

}
