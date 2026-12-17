import os
import glob
import pandas as pd
import numpy as np
import openpyxl
def handle(file_path):
    # 处理文件的逻辑
    data =pd.read_table(file_path, header=None)  # 读取文件数据
    data_list = []
    for line in data.values:
        line_temp = [int(x) for x in line[0].split(' ') if x != '']  # 从每行数据中提取有效数字
        data_list.append(line_temp)
    # 从文件名中提取区站号
    file_name = os.path.basename(file_path)
    station_code = file_name.split('-')[0]  # 提取第一个 '-' 前面的内容作为区站号
    df = pd.DataFrame(data_list, columns=['观测年', '观测月', '观测日', '观测小时', '空气温度', '露点温度', '海平面气压', '风向', '风速', '天空条件总覆盖范围代码',
                                          '液体沉淀深度尺寸-一小时持续时间', '液体沉淀深度尺寸-六小时持续时间'])  # 构建DataFrame
    # 对数据中-9999的缺失值进行NaN替换
    # df = df.replace(-9999, np.nan)
    # 数据说明文档中表示原始数据中温度、露点温度、气压、风速、降雨量的换算系数为10，所以要对原始数据中的对应数据除以10，进行换算。
    df['空气温度'] = df['空气温度'] / 10
    df['露点温度'] = df['露点温度'] / 10
    df['海平面气压'] = df['海平面气压'] / 10
    df['风速'] = df['风速'] / 10
    df['液体沉淀深度尺寸-一小时持续时间'] = df['液体沉淀深度尺寸-一小时持续时间'] / 10
    df['液体沉淀深度尺寸-六小时持续时间'] = df['液体沉淀深度尺寸-六小时持续时间'] / 10
    # 为了便于后续重采样分析数据，给数据增加一个DataFrame列
    df['Date'] = pd.PeriodIndex(year=df['观测年'], month=df['观测月'], day=df['观测日'], hour=df['观测小时'], freq='H')
    # 添加新区站号列，并填充值
    df['区站号'] = station_code
    df = df.set_index(df['Date'])
    df.drop(columns='Date', inplace=True)
    return df  # 返回处理后的DataFrame
folder_path = "E:\\气象数据\\2023\\*"
# 使用glob模块匹配文件路径
files = glob.glob(folder_path)
if len(files) == 0:
    print("文件夹内没有文件！")
else:
    for file_path in files:
        # 获取文件名
        file_name = os.path.basename(file_path)
        # 执行handle函数并输出文件名
        df=handle(file_path)
        df.to_excel("E:\\气象数据\\2023表格\\"+file_name+".xlsx")
        print(f"已处理文件：{file_name}")