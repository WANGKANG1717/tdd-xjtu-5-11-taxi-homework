# Fizz Buzz TDD 练习

## Setup

* JDK 11.0.2 (build 11.0.2+9), <https://jdk.java.net/archive/>
* Gradle 8.7, <https://gradle.org/releases/>

## 题目

你是一名体育老师，共有20名学生在上课。在某次课距离下课还有五分钟时，你决定做一个游戏，让所有学生拍成一队，然后按顺序报数。游戏的规则是：

1. 如果所报数字是 3 的倍数，要说 “Fizz”
2. 如果所报数字是 5 的倍数，要说 “Buzz”
3. 如果所报数字包含 3，要说 “Fizz”
4. 如果所报数字包含 5，要说 “Buzz” 
5. 如果所报数字既满足 “Fizz” 又满足 “Buzz”，要说 “FizzBuzz”

现在需要完成一个程序来模拟这个游戏，输出这些学生应该报数的数或单词。

输出（片段）
```
1
2
Fizz
4
Buzz
Fizz
7
8
Fizz
Buzz
11
Fizz
Fizz
14
FizzBuzz
16
17
Fizz
19
Buzz
```

