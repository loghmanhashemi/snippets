import numpy as np
import pandas as pd
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
                    index =["Ohio", "Colorado", "Utah", "New York"],
                    columns = ["one", "two", "three", "four"])
print(data)
print('-----------------')
print(data.loc["Colorado"])
print('-----------------')
print(data.loc[["Colorado", "New York"]])
print('-----------------')
print(data.loc["Colorado", ["two", "three"]])
"""
          one  two  three  four
Ohio        0    1      2     3
Colorado    4    5      6     7
Utah        8    9     10    11
New York   12   13     14    15
-----------------
one      4
two      5
three    6
four     7
Name: Colorado, dtype: int64
-----------------
          one  two  three  four
Colorado    4    5      6     7
New York   12   13     14    15
-----------------
two      5
three    6
Name: Colorado, dtype: int64

"""