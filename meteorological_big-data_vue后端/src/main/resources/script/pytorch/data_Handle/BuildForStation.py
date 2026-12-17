import pandas as pd

# 加载Excel文件
xls = pd.ExcelFile('提取表格_省份.xlsx')  # 替换'your_file.xlsx'为你的Excel文件路径

# 初始化一个空列表来存储整合后数据的DataFrame
all_dfs = []

# 遍历Excel文件中的所有工作表
for sheet_name in xls.sheet_names:
    # 读取每个工作表的所有列
    df = pd.read_excel(xls, sheet_name=sheet_name)

    # 将每个工作表的数据追加到all_dfs列表中
    all_dfs.append(df)

# 使用pd.concat()函数整合所有DataFrame
all_data = pd.concat(all_dfs, ignore_index=True)

# 输出整合后的数据到一个新的Excel文件或者查看数据
all_data.to_excel('combined_data.xlsx', index=False)  # 导出整合后数据到新的Excel文件

# 或者
# print(all_data)  # 在控制台打印整合后的数据