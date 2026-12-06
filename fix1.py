import io
import re

p = r'D:\study\mitv-launcher\src\com\hua\tvlauncher\MainActivity.java'
s = io.open(p, encoding='utf-8').read()

# 删除 CFR 生成的 this$0 字段及初始化块
s = re.sub(
    r'\n\s*final MainActivity this\$0;\s*\n\s*\{\s*\n\s*MainActivity\.this\$0 = mainActivity;\s*\n\s*\}',
    '', s)
# 匿名类里直接访问外部实例成员
s = s.replace('MainActivity.this$0.', '')
s = s.replace('MainActivity.this$0', 'MainActivity.this')

io.open(p, 'w', encoding='utf-8', newline='\n').write(s)
print('done, remaining this$0:', s.count('this$0'))
