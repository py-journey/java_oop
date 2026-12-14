public class StringDemo {
    public static void main(String[] args) {
        //String：不可变的对象
        String str = "hello";

        str = str + " java";
        //实际上并没有修改数据，只是重新开辟空间拼接
        System.out.println(str);

        //String常见方法
        //1. str.length()：获取字符串长度
        System.out.println(str.length());

        //2. str.charAt(索引)：根据索引获取字符
        System.out.println(str.charAt(4));

        //3. equals()：比较是否相等

        //4. equalsIgnoreCase()	忽略大小写比较

        //5. contains()	是否包含内容

        //6. substring() 截取字符串

        //7. indexOf(“字符”)	查找位置

        //8. replace(“旧内容”,"新内容") 替换内容

        //9. trim()	去除首尾空格

        //10. split() 分割字符串

        //11. isEmpty()	是否为空字符串
    }
}
