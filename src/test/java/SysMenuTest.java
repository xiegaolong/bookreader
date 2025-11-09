import com.alibaba.fastjson.JSONObject;
import com.bookreader.BookReaderApplication;
import com.bookreader.entity.SysMenu;
import com.bookreader.entity.SysUser;
import com.bookreader.mapper.SysUserMapper;
import com.bookreader.service.SysMenuService;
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
public class SysMenuTest {

    @Resource
    private SysMenuService sysMenuService;


    @Test
    public void addtest() {
        SysMenu sysMenu = new SysMenu();
        sysMenu.setMenuName("资金分析报表");
        sysMenu.setParentId(1L);

        sysMenuService.save(sysMenu);
    }

}
