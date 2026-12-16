def TargetFind(target, numbers: list):
    result = []
    
    for index in range(len(numbers)):
        index_a = index + 1
        for index_a in range(len(numbers)):
            if numbers[index] + numbers[index_a] == target:
                result.append(index)
                result.append(index_a)
                return result
    
    
  

print(TargetFind(10,[34,5,33,1,222,3,44,66,7,5]))         
    
        
         



