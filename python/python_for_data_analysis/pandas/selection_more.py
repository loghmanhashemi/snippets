import numpy as np
import pandas as pd
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
                    index =["Ohio", "Colorado", "Utah", "New York"],
                    columns = ["one", "two", "three", "four"])
print(data)
print("------------")
print(data.loc[:"Utah", "two"])
print("------------")
print(data.iloc[:, :3])
print("------------")  
print(data.three)  # this is attribute not ordinal  
print("------------")  
print(data.iloc[:, :3][data.three > 5])
print("------------")
print(data.loc[data.three > 2])

"""
          one  two  three  four
Ohio        0    1      2     3
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15
------------
Ohio        1
Colorado    5
Utah        9
Name: two, dtype: int64
------------
          one  two  three
Ohio        0    1      2
Colorado    4    5      6
Utah        8    9     10
New York   12   13     14
------------
Ohio         2
Colorado     6
Utah        10
New York    14
Name: three, dtype: int64
------------
          one  two  three
Colorado    4    5      6
Utah        8    9     10
New York   12   13     14
------------
          one  two  three  four
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15


"""
