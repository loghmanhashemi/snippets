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