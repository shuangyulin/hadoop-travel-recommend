# # -*- coding: utf-8 -*-

# 数据爬取文件

import scrapy
import pymysql
import pymssql
from ..items import NingbosightItem
import time
from datetime import datetime,timedelta
import datetime as formattime
import re
import random
import platform
import json
import os
import urllib
from urllib.parse import urlparse
import requests
import emoji
import numpy as np
from DrissionPage import Chromium
import pandas as pd
from sqlalchemy import create_engine
from selenium.webdriver import ChromeOptions, ActionChains
from scrapy.http import TextResponse
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.wait import WebDriverWait
import pandas as pd
from sqlalchemy import create_engine
from selenium.webdriver import ChromeOptions, ActionChains
from scrapy.http import TextResponse
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.wait import WebDriverWait
from selenium.webdriver.chrome.service import Service
# 宁波景点
class NingbosightSpider(scrapy.Spider):
    name = 'ningbosightSpider'
    custom_settings = {
        'HTTPERROR_ALLOWED_CODES': [400,403],
        'RETRY_HTTP_CODES': [500, 503]
    }
    spiderUrl = 'https://you.ctrip.com/sightlist/ningbo83/s0-p{}.html'
    start_urls = spiderUrl.split(";")
    protocol = ''
    hostname = ''
    realtime = False


    def __init__(self,realtime=False,*args, **kwargs):
        super().__init__(*args, **kwargs)
        self.realtime = realtime=='true'

    def start_requests(self):

        plat = platform.system().lower()
        if not self.realtime and (plat == 'linux' or plat == 'windows'):
            connect = self.db_connect()
            cursor = connect.cursor()
            if self.table_exists(cursor, 'x80l1844_ningbosight') == 1:
                cursor.close()
                connect.close()
                self.temp_data()
                return
        pageNum = 1 + 1

        for url in self.start_urls:
            if '{}' in url:
                for page in range(1, pageNum):

                    next_link = url.format(page)
                    yield scrapy.Request(
                        url=next_link,
                        callback=self.parse
                    )
            else:
                yield scrapy.Request(
                    url=url,
                    callback=self.parse
                )

    # 列表解析
    def parse(self, response):
        _url = urlparse(self.spiderUrl)
        self.protocol = _url.scheme
        self.hostname = _url.netloc
        plat = platform.system().lower()
        if not self.realtime and (plat == 'linux' or plat == 'windows'):
            connect = self.db_connect()
            cursor = connect.cursor()
            if self.table_exists(cursor, 'x80l1844_ningbosight') == 1:
                cursor.close()
                connect.close()
                self.temp_data()
                return
        list = response.css('div.list_wide_mod2 div.list_mod2')
        for item in list:
            fields = NingbosightItem()
            if '(.*?)' in '''div.rdetailbox dl dt a::text''':
                try:
                    fields["sightname"] = str( re.findall(r'''div.rdetailbox dl dt a::text''', item.extract(), re.DOTALL)[0].strip())

                except:
                    pass
            else:
                try:
                    fields["sightname"] = str( self.remove_html(item.css('''div.rdetailbox dl dt a::text''').extract_first()))

                except:
                    pass

            if '(.*?)' in '''div.leftimg img::attr(src)''':
                try:
                    fields["imgurl"] = str( re.findall(r'''div.leftimg img::attr(src)''', item.extract(), re.DOTALL)[0].strip())

                except:
                    pass
            else:
                try:
                    fields["imgurl"] = str( self.remove_html(item.css('''div.leftimg img::attr(src)''').extract_first()))

                except:
                    pass

            if '(.*?)' in '''b.hot_score_number::text''':
                try:
                    fields["hotscore"] = float( re.findall(r'''b.hot_score_number::text''', item.extract(), re.DOTALL)[0].strip())
                except:
                    pass
            else:
                try:
                    fields["hotscore"] = float( self.remove_html(item.css('b.hot_score_number::text').extract_first()))
                except:
                    pass

            if '(.*?)' in '''a.score strong::text''':
                try:
                    fields["score"] = float( re.findall(r'''a.score strong::text''', item.extract(), re.DOTALL)[0].strip())
                except:
                    pass
            else:
                try:
                    fields["score"] = float( self.remove_html(item.css('a.score strong::text').extract_first()))
                except:
                    pass

            if '(.*?)' in '''dd.ellipsis::text''':
                try:
                    fields["address"] = str( re.findall(r'''dd.ellipsis::text''', item.extract(), re.DOTALL)[0].strip())

                except:
                    pass
            else:
                try:
                    fields["address"] = str( self.remove_html(item.css('''dd.ellipsis::text''').extract_first()))

                except:
                    pass

            if '(.*?)' in '''a.recomment::text''':
                try:
                    fields["recommentnum"] = int( re.findall(r'''a.recomment::text''', item.extract(), re.DOTALL)[0].strip().replace('(', '').replace('条点评)', ''))
                except:
                    pass
            else:
                try:
                    fields["recommentnum"] = int( self.remove_html(item.css('a.recomment::text').extract_first()).replace('(', '').replace('条点评)', ''))
                except:
                    pass

            if '(.*?)' in '''span.sightc a::text''':
                try:
                    fields["commentuser"] = str( re.findall(r'''span.sightc a::text''', item.extract(), re.DOTALL)[0].strip())

                except:
                    pass
            else:
                try:
                    fields["commentuser"] = str( self.remove_html(item.css('''span.sightc a::text''').extract_first()))

                except:
                    pass

            try:
                fields["commenttext"] = str( item.xpath('''.//p[@class="bottomcomment ellipsis open_popupbox_a"]/text()''').extract()[0].strip())

            except:
                pass
            if '(.*?)' in '''div.leftimg a::attr(href)''':
                try:
                    fields["detailurl"] = str( re.findall(r'''div.leftimg a::attr(href)''', item.extract(), re.DOTALL)[0].strip())

                except:
                    pass
            else:
                try:
                    fields["detailurl"] = str( self.remove_html(item.css('''div.leftimg a::attr(href)''').extract_first()))

                except:
                    pass

            yield fields


    # 数据清洗
    def pandas_filter(self):
        engine = create_engine('mysql+pymysql://root:123456@localhost/spiderx80l1844?charset=UTF8MB4')
        df = pd.read_sql('select * from ningbosight limit 50', con = engine)

        # 重复数据过滤
        df.duplicated()
        df.drop_duplicates()

        #空数据过滤
        df.isnull()
        df.dropna()

        # 填充空数据
        df.fillna(value = '暂无')

        # 异常值过滤

        # 滤出 大于800 和 小于 100 的
        a = np.random.randint(0, 1000, size = 200)
        cond = (a<=800) & (a>=100)
        a[cond]

        # 过滤正态分布的异常值
        b = np.random.randn(100000)
        # 3σ过滤异常值，σ即是标准差
        cond = np.abs(b) > 3 * 1
        b[cond]

        # 正态分布数据
        df2 = pd.DataFrame(data = np.random.randn(10000,3))
        # 3σ过滤异常值，σ即是标准差
        cond = (df2 > 3*df2.std()).any(axis = 1)
        # 不满⾜条件的⾏索引
        index = df2[cond].index
        # 根据⾏索引，进⾏数据删除
        df2.drop(labels=index,axis = 0)

    # 去除多余html标签
    def remove_html(self, html):
        if html == None:
            return ''
        pattern = re.compile(r'<[^>]+>', re.S)
        return pattern.sub('', html).strip()

    # 数据库连接
    def db_connect(self):
        type = self.settings.get('TYPE', 'mysql')
        host = self.settings.get('HOST', 'localhost')
        port = int(self.settings.get('PORT', 3306))
        user = self.settings.get('USER', 'root')
        password = self.settings.get('PASSWORD', '123456')

        try:
            database = self.databaseName
        except:
            database = self.settings.get('DATABASE', '')

        if type == 'mysql':
            connect = pymysql.connect(host=host, port=port, db=database, user=user, passwd=password, charset='utf8mb4')
        else:
            connect = pymssql.connect(host=host, user=user, password=password, database=database)
        return connect

    # 断表是否存在
    def table_exists(self, cursor, table_name):
        cursor.execute("show tables;")
        tables = [cursor.fetchall()]
        table_list = re.findall('(\'.*?\')',str(tables))
        table_list = [re.sub("'",'',each) for each in table_list]

        if table_name in table_list:
            return 1
        else:
            return 0

    # 数据缓存源
    def temp_data(self):

        connect = self.db_connect()
        cursor = connect.cursor()
        sql = '''
            insert into `ningbosight`(
                id
                ,sightname
                ,imgurl
                ,hotscore
                ,score
                ,address
                ,recommentnum
                ,commentuser
                ,commenttext
                ,detailurl
            )
            select
                id
                ,sightname
                ,imgurl
                ,hotscore
                ,score
                ,address
                ,recommentnum
                ,commentuser
                ,commenttext
                ,detailurl
            from `x80l1844_ningbosight`
            where(not exists (select
                id
                ,sightname
                ,imgurl
                ,hotscore
                ,score
                ,address
                ,recommentnum
                ,commentuser
                ,commenttext
                ,detailurl
            from `ningbosight` where
                `ningbosight`.id=`x80l1844_ningbosight`.id
            ))
            order by rand()
            limit 50;
        '''

        cursor.execute(sql)
        connect.commit()
        connect.close()
