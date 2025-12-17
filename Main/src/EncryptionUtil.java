import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Properties;

public class EncryptionUtil {//加解密程序
    private static final String Algorithm = "AES";//使用AES算法
    private static final String Secret_key=System.getenv("AES_ENCRYPTION_KEY");//加解密敏感信息的密钥
    /**加密过程：
      1. 明文 -> UTF-8字节数组
      2. 使用AES算法和密钥加密
      3. 生成加密后的字节数组
      4. Base64编码（便于存储和传输）
     */
    public static String Encrypt(String plainText){//加密明文
        try {
            byte[] keyBytes=Secret_key.getBytes(StandardCharsets.UTF_8);//转换为UTF-8的字节数组
            SecretKeySpec key = new SecretKeySpec(keyBytes, Algorithm);//创建密钥
            Cipher cipher=Cipher.getInstance(Algorithm);//获取密码器
            cipher.init(Cipher.ENCRYPT_MODE,key);//初始化密码器为加密模式
            byte[] encryptedBytes=cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));//加密
            return Base64.getEncoder().encodeToString(encryptedBytes);//用base64编码防止乱码
        }catch (Exception e){
            System.out.println("Encrypt faile:"+e.getMessage());//加密失败输出错误信息
            return null;
        }
    }
    public static String Decrypt(String encryptedText){//解密密文
        try {
            byte[] keyBytes=Secret_key.getBytes(StandardCharsets.UTF_8);//转换为UTF-8的字节数组
            SecretKeySpec key = new SecretKeySpec(keyBytes, Algorithm);//创建密钥
            Cipher cipher=Cipher.getInstance(Algorithm);//获取密码器
            cipher.init(Cipher.DECRYPT_MODE,key);//初始化密码器为解密模式
            byte[] decodedBytes=Base64.getDecoder().decode(encryptedText);//base64解码
            byte[] decryptedBytes=cipher.doFinal(decodedBytes);//获得解密后的字节数组
            return new String(decryptedBytes,StandardCharsets.UTF_8);//变回字符串
        }catch (Exception e){
            System.out.println("Decrypt faile"+e.getMessage());//解密失败输出错误信息
            return null;
        }
    }
//    // 测试方法
//    public static void main(String[] args) {
//        String original = "123456abc";
//        System.out.println("原始: " + original);
//
//        String encrypted = Encrypt(original);
//        System.out.println("加密后: " + encrypted);
//
//        String decrypted = Decrypt(encrypted);
//        System.out.println("解密后: " + decrypted);
//
//        System.out.println("匹配: " + original.equals(decrypted));
//    }
}