class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        res =  set()

        for i in bulbs:
            if i in res:
                res.remove(i)
            else:
                res.add(i)
        return sorted(res)