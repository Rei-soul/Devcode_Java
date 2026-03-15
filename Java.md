# Java
```
public class test {
   public test() {
   }

   public static void main(String[] var0) {
      System.out.println("Hello World");
   }
}
```
static 表示类的静态成员
类内的 static 成员（变量 / 方法）：属于整个类，而非某个对象，所有对象共享这一份数据/方法。
和C++中的static区别：
1. C++中的static成员变量：属于类，但需要在类外进行定义和初始化；
    Java中的static成员变量：直接在类内定义和初始化。
2. C++中的static成员函数：只能访问static成员变量；
    Java中的static方法：只能访问static成员变量和调用其他static方法，不能访问实例成员。
```
#include <iostream>
using namespace std;

class Student {
public:
    // 静态成员变量：所有Student对象共享
    static int totalCount; 
    string name;
    
    // 构造函数：创建对象时计数+1
    Student(string n) : name(n) {
        totalCount++;
    }
    
    // 静态成员方法：只能访问静态成员
    static void showTotal() {
        cout << "总人数：" << totalCount << endl;
        // cout << name << endl; // 错误：静态方法不能访问非静态成员
    }
};

// 静态成员变量必须在类外初始化
int Student::totalCount = 0; 

int main() {
    Student s1("张三");
    Student s2("李四");
    
    // 访问静态成员：可以通过对象/类名（推荐类名）
    cout << s1.totalCount << endl; // 2
    Student::showTotal(); // 总人数：2
    return 0;
}
```
**静态方法（Static Method）：属于类的方法，而非对象的方法 —— 调用时不需要创建类的实例（对象），直接通过 “类名。方法名” 调用即可（这也是为什么main方法必须是 static：程序启动时还没有任何对象，只能通过类名调用 main）。**
## break和continue
特殊用法：带标号的break和continue语句
```
loop:while(true){
    for(int i=0;i<1;i++){
        switch(i){
            case 0:
            case 1:
            break loop;
        }
    }
}
test: for(){
    while(){
        if(){
            ...
            continue test;
        }
    }
}
```
## 增强for循环
Java 5的新特色. 又叫foreach循环
用来对数组或者集合对象进行遍历
```
for (元素类型 变量名 : 要遍历的数组/集合) {
    // 循环体：对变量名（当前遍历的元素）进行操作
}
```
```
package ClasStudy;
public class ClasStudy {
    public static void main(String args[]){
        String[] fruits={"a","b","c"};
        for(String i:fruits){
            System.out.println(i);
        }
    }
}
```
输出
```
a
b
c
```
## package
```
package nwpu.cs;
public class test
```
说明test.java必须在nwpu文件夹里的cs文件夹中
**而且在cmd执行时必须在nwpu的上一级目录运行,而且要写全限定类名**
## 类型推断var
==C++的auto
## 初始化问题
成员变量会分配初始值
局部变量不会分配初始值
## 改进的switch
java 14新增：
```
int day=3;
String dayType = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7 -> "Weekend";
    default -> "Invalid day";
};
System.out.println(dayType); //输出"Weekday"
```
改进：switch可以赋值了，而且->和yield语法可以防止case穿透
## 访问权限
### private
不管是 private 修饰的类函数（静态方法） 还是对象函数（实例方法）,相当于方法是当前类的 “私有工具”，对外完全隐藏。
```
public class Student {
    // 1. private 实例方法（对象函数）
    private void showPrivateInstance() {
        System.out.println("我是private实例方法，只能在Student类内部调用");
    }

    // 2. private 静态方法（类函数）
    private static void showPrivateStatic() {
        System.out.println("我是private静态方法，只能在Student类内部调用");
    }

    // 3. 公共方法（内部调用private方法）
    public void callPrivateMethod() {
        // ✅ 本类内部：可以调用private实例方法
        this.showPrivateInstance();
        // ✅ 本类内部：可以调用private静态方法
        Student.showPrivateStatic();
    }

    public static void main(String[] args) {
        // 测试本类内部调用
        Student stu = new Student();
        stu.showPrivateInstance(); // ✅ 本类main方法，能调用private实例方法
        Student.showPrivateStatic(); // ✅ 本类main方法，能调用private静态方法
    }
}

// 另一个类（哪怕同包）
class Test {
    public static void main(String[] args) {
        Student stu = new Student();
        // ❌ 报错：showPrivateInstance()是private，无法访问
        stu.showPrivateInstance();
        // ❌ 报错：showPrivateStatic()是private，无法访问
        Student.showPrivateStatic();

        // ✅ 只能通过public方法间接调用（如果类内部提供了入口）
        stu.callPrivateMethod();
    }
}
```
## 构造函数
与C++核心相同点：
1. 命名规则：构造函数名必须和类名完全一致（大小写也一致，Java 对大小写敏感，C++ 同理），且没有返回值类型（连void都不能写，这是和普通方法最核心的区别）。
你的代码：public Student(String name) → 类名是Student，构造函数名也是Student，无返回值，符合这个规则；
2. 支持重载：一个类可以有多个构造函数，参数列表（个数 / 类型 / 顺序）不同即可（C++ 和 Java 都支持）。
```
// 无参构造
public Student() {}
// 有参构造
public Student(String name) { this.name = name; }
```
## IO函数:
### 读入：
1. 用Scanner类：
```
...
Scanner sc=new Scanner(System.in);
String data=sc.next();//读取一个单词
String data=sc.nextLine();//读整行字符串（支持空格）
int data=sc.nextInt();
double data=sc.nextDouble();
boolean data=sc.nextBoolean();
...
```
这里的System.in是标准输入流，指向键盘。
注意，System.in会随着sc.close()关闭而关闭，没法再打开了！
## “死了都要try，不catch到异常不痛快”
```
// 方式1：基础版（需手动关闭资源）
try {
    // 可能出错的代码
} catch (异常类型 变量名) {
    // 出错后的处理逻辑
} finally {
    // 无论是否出错，都会执行（比如手动关闭流）
}

// 方式2：自动关闭资源版（推荐，Java 7+）
try (需要自动关闭的资源声明) {
    // 可能出错的代码
} catch (异常类型 变量名) {
    // 出错处理
}
```