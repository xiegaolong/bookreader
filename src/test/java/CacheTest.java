import com.alibaba.fastjson2.JSON;
import com.bookreader.dto.ShareDto;
import com.bookreader.utils.CacheUtils;

/**
 * @author gaolong.xie
 * @date 2026/1/21
 * @description
 */
public class CacheTest {


    public static void main(String[] args) {

        String key = CacheUtils.generateKey();
        System.out.println(key);

        ShareDto dto = new ShareDto("cmas","123");
        CacheUtils.put(key, dto);

        ShareDto dto1 = CacheUtils.get(key);
        System.out.println(JSON.toJSONString(dto1));

    }
}




