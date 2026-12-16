import numpy as np
import pandas as pd
obj2 = pd.Series([1,2,3],index=["a","b","c"])
print(obj2)
print(obj2.loc["b":"c"]) # equals: print(obj2.loc[["b","c"]])
data = pd.DataFrame(np.arange(16).reshape((4, 4)),
                    index =["Ohio", "Colorado", "Utah", "New York"],
                    columns = ["one", "two", "three", "four"])


print(data[:2])
print(data[data["three"] > 5])
print(data < 5)
data[data < 5] = 0
print(data)