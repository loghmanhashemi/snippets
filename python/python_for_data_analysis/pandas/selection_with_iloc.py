import numpy as np
import pandas as pd
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
                    index =["Ohio", "Colorado", "Utah", "New York"],
                    columns = ["one", "two", "three", "four"])
print(data)
print('-----------------')
print(data.iloc[2])
print('-----------------')
print(data.iloc[[2, 1]])
print('-----------------')
print(data.iloc[2, [3, 0, 1]])
print('-----------------')
print(data.iloc[[1, 2], [3, 0, 1]])
"""
          one  two  three  four
Ohio        0    1      2     3
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15
-----------------
one       8
two       9
three    10
four     11
Name: Utah, dtype: int64
-----------------
          one  two  three  four
Utah        8    9     10    11
Colorado    4    5      6     7
-----------------
four    11
one      8
two      9
Name: Utah, dtype: int64
-----------------
          four  one  two
Colorado     7    4    5
Utah        11    8    9

"""