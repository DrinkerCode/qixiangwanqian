import os
import shutil

# 源文件夹路径
source_folder1 = 'E:\\气象数据\\2023'
source_folder2 = 'E:\\气象数据\\2019'

# 目标文件夹路径
target_folder = 'E:\\气象数据\\2019表格'

# 确保目标文件夹存在
if not os.path.exists(target_folder):
    os.makedirs(target_folder)

# 遍历第一个源文件夹
for file_name in os.listdir(source_folder1):
         # 假设数据文件为CSV格式，根据实际情况调整
        station1, _1, year1 = file_name.split('-')
        # 构建第二个源文件夹中对应文件的路径
        for file_name in  os.listdir(source_folder2):
            station2, _2, year2 = file_name.split('-')
            if(station1==station2):
                print(station1)
                target_file_path = os.path.join(target_folder, file_name)
                # 构建第二个源文件夹中文件的完整路径
                second_file_path = os.path.join(source_folder2, file_name)
                # 复制文件到目标文件夹
                shutil.copy(second_file_path, target_file_path)
                print(f'Copied {second_file_path} to {target_file_path}')
                break;


print('Finished copying files.')