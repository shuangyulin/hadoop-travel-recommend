# 数据容器文件

import scrapy

class SpiderItem(scrapy.Item):
    pass

class NingbosightItem(scrapy.Item):
    # 景点名称
    sightname = scrapy.Field()
    # 图片
    imgurl = scrapy.Field()
    # 热度
    hotscore = scrapy.Field()
    # 评分
    score = scrapy.Field()
    # 地点
    address = scrapy.Field()
    # 点评数
    recommentnum = scrapy.Field()
    # 点评用户
    commentuser = scrapy.Field()
    # 评论内容
    commenttext = scrapy.Field()
    # 详情地址
    detailurl = scrapy.Field()

