# Java
## 类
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
    **Java中的static方法：只能访问static成员变量和调用其他static方法，不能访问实例成员。**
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
### 调用函数
对于静态函数，调用方法：
```
类名.静态方法名；//推荐
对象名.静态方法名；//不推荐
```
在同一个类内调用静态方法，可以省略类名
```
静态方法名;
```
```
public class E0301StaticMethodDemo {
public static void main(String[] args) {
System.out.println(Who());
System.out.println(Parterner.Who());
}
public static String Who() {
return "E0301StaticMethodDemo.Who()";
}
}
class Parterner {
public static String Who() {
    return "Parterner.Who()";
} 
}
```
### 变量
在 Java 中，类变量（静态变量） 和 实例变量（成员变量） 都有默认初始值，而局部变量（方法内的变量）没有。
1. 类变量（静态）
   类中、方法外，加 static
```
class SampleStaticClass {static int x; }
public class E0302StaticVariableDemo {
public static void main(String[] args) {
SampleStaticClass.x = 20; System.out.println("A.x -- " + 
SampleStaticClass.x);
SampleStaticClass object = new SampleStaticClass();
object.x = SampleStaticClass.x + 20; 
System.out.println("ob.x -- " + object.x);
SampleStaticClass.x = object.x - 10; 
System.out.println("A.x -- " + SampleStaticClass.x);
System.out.println("ob.x -- " + object.x);
SampleStaticClass object2 = new SampleStaticClass();
object2.x = (object2.x * 2) + (SampleStaticClass.x - 10 + 
object.x);
System.out.println("A.x -- " + SampleStaticClass.x);
System.out.println("ob.x -- " + 
object.x);System.out.println("ob1.x -- " + object2.x);
}}
```
上面的所有x都是一个x。
在java中static存在一个叫Static Memory的地方存放static，相当于全局共享。
2. 实例变量（成员）
   类中、方法外，不加 static
3. 局部变量
   方法 / 代码块内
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
```
int[] arr=new int[]{5,9,8};
        for(int i:arr){
            System.out.print(i);
    }
```
输出：
```
598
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
## 异常处理——“死了都要try，不catch到异常不痛快”
```
// 方式1：基础版（需手动关闭资源）
try {
    // 可能出错的代码
} catch (异常类型 变量名) {
    // 出错后的处理逻辑
} catch (异常类型 变量名) {
    // 出错后的处理逻辑
} catch (异常类型 变量名) {
    // 出错后的处理逻辑
} 
//特殊的写在前面的catch，一般的写在后面
finally {
    // 无论是否出错，都会执行（比如手动关闭流）
    
}

// 方式2：自动关闭资源版（推荐，Java 7+）
try (需要自动关闭的资源声明) {
    // 可能出错的代码
} catch (异常类型 变量名) {
    // 出错处理
}
```
错误处理代码与业务代码分离
### java异常分类：检查型异常和非检查型异常
前者是编译器会检查代码中是否对这些异常进行处理，如果没有针对的try-catch，编译器会报错。如果想通过编译，就可以throws抛出异常。
检查型异常通常是外部错误，让程序员有机会处理这些异常。
继承自Exception类，但不包括RuntimeException及其子类。
后者是代码编译器不检查的问题，包括RuntimeException和Error。
e.g.
StackOverflowError属于Error类，而非Exception类，代表严重的系统错误，通常由虚拟机或底层问题导致，程序无法通过捕获来恢复执行，程序将退出。
### InputMismatchException
InputMismatchException 是 Java 内置的一个异常类（属于 java.util 包），专门用来表示：
当你用 Scanner 工具读取数据时，实际输入的内容类型和你期望的类型不匹配 时触发的错误。
## throws
当一个方法可能抛出检查型异常，但你不想 / 不需要在方法内部用 try-catch 处理时，就可以用 throws 声明：
“这个方法可能会出 XX 异常，我不处理，交给调用这个方法的代码去处理！”
在有些情况下，一个方法并不需要处理它所生成的异常，而是向上
传递，由调用它的方法来处理这些异常，这时就要用到throws子句。它
包含在方法的声明中，其格式如下：
```
returnType methodName ([paramlist]) throws exceptionList
```
exceptionList中可以声明多个异常，用逗号隔开。
通过throws子句声明异常说明：如果异常没有在当前的try…catch中
处理，则它必须将异常抛弃给上一级调用它的方法。如果异常被回溯到
main方法仍旧没有处理，则程序将出错，终止运行。
```
void myMethod(<参数定义>) throws xxException
{ //xxException可以是自定义异常，也可以是Java提供的异常
 try {
……
throw new ExceptionType(); //检测到异常状况可以主动抛出异常
……
 }
catch (ExceptionType ex) {
……
throw new MyException(); //必要的处理后可以再次抛出异常
 } finally {
//资源清理工作
 } 
}
```
## 数组
### 创建数组
```
DataType[] arr=new DataType[元素个数];
int arr[]=new int[3]{1,1,1};
```
new之后创建数组元素，每个值都是默认值
数组也是一个类，包含数组本身和一个public final修饰的只读的length，存储是数组长度。
下标可以是表达式
```
arr.length();
```
java数组名可以赋值，就相当于指针引用
### 复制数组
System类提供的方法：
```
System.arraycopy(copyfrom,2,copyTo,0,7);
```
```
System.arraycopy(Object sourse,int srcIndex,Object dest,int destIndex,int length);
```
当数组元素是引用时，这种复制时是**浅拷贝（shallow copy）**
结果是，新对象中的引用类型字段实
际上仍然指向原始对象中的同一个对象，而不是指向一个新的复制品。
还有一种**深拷贝**
## 形参和实参

## 重载——Overloading
方法名和参数类型一起，构成方法签名（**不包括返回类型**）
System.out.println()实际上就有很多重载
```
println(Object x)
long
int
double
char
char[]
...
```
方法重载又叫**编译时多态**。
多态：**对象用自己的方式，响应相同的消息**或者**相同的名字，执行不同的动作**
通过方法重载实现了静态多态性，即在编译时实现，而不是在运行时实现。

## java的包
### java.lang
java.lang 包是一个基础包，所以 java.lang 中的所有类都会自
动导入到每个程序中。
这就是为什么能够使用类名 String 而不是 java.lang.String，以及 
Math.sqrt()而不是 java.lang.Math.sqrt()。
### 其它
包中的类自动访问同一包中的其他类；也就是说，一个类不必从定义
它的包中导入类。
### javadoc和java API
大多数 Java API 的文档是使用称为Javadoc 的系统来生成的。
Javadoc 文档是根据 Java 源代码文件中的特殊注释来产生的。
即
/** */
javadoc 的工具可以读取 Java 源代码文件，提取它找到的任何 
Javadoc 注释，并创建一组包含格式良好、相互链接的注释的 
Web 页面。
#### Javadoc格式
Javadoc 注释旨在显示在网页上，所以注释
可以包含 HTML 标记命令。javadoc 工具会将注释说明中的任何 HTML 
命令复制到它创建的网页中。还可以包括 doc 标记，这些标记由 javadoc 工具作为命令处理。文档标签的名称以字符“@”开头。
在命令行生成javadoc:
```
javadoc -encoding UTF-8 -d E0307_Javadoc E0307SimpleCalculator.java
```
## 静态导入
Java 的静态导入（import static）是 JDK 5 引入的一项特性，它允许你在代码中直接使用其他类的静态成员（包括静态变量和静态方法），而无需指定类名前缀。 
核心区别
普通导入 (import)：导入的是类或接口。在使用其成员时，仍需通过 类名.成员名 的方式调用。
静态导入 (import static)：导入的是类的静态成员。导入后可以像使用当前类定义的成员一样，直接写成员名调用。
```
public class Test {
    public static void main(String[] args) {
        // 必须通过 Math 类名调用
        double r = Math.sqrt(Math.PI); 
    }
}

```
```
import static java.lang.Math.PI;   // 导入特定静态变量
import static java.lang.Math.sqrt; // 导入特定静态方法
// 或者使用通配符导入全部：import static java.lang.Math.*;

public class Test {
    public static void main(String[] args) {
        // 直接使用，无需 Math. 前缀
        double r = sqrt(PI); 
    }
}
```
**使用建议**
优点：简化代码，特别是在频繁使用常量类或工具类（如 JUnit 的 Assert 方法、Math 函数）时，能显著提升可读性。 
注意点： 
命名冲突：如果当前类中有同名方法，或者同时静态导入了两个拥有同名成员的类，编译器会报错。
过度使用：滥用静态导入会导致代码来源不明（不知道某个方法属于哪个类），增加维护难度。因此，Oracle 官方建议仅在非常频繁使用某些静态资源时才考虑使用。
## 函数的前置条件和后置条件
在编程和软件工程中，函数的前置条件和后置条件是契约式设计（Design by Contract, DbC）中的两个核心概念。契约式设计是一种为确保软件模块（如函数、方法或类）之间正确交互的方法论。
函数的前置条件和后置条件通常在文档中描述，这样可以让其他程序员了解怎样使用函数，以及可以期待什么样的结果。
|特性|前置条件|后置条件|
|:---:|:---:|:---:|
|发生时间|函数开始执行前|函数正常返回时|
|约束对象|函数的输入参数或系统状态|函数的返回值或修改后的状态|
|违约后果|属于调用者的 Bug（如传了 null）|属于函数实现的 Bug（逻辑错误）|
## 
