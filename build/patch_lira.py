from fontTools.ttLib import TTFont
from fontTools.pens.ttGlyphPen import TTGlyphPen
from fontTools.pens.transformPen import TransformPen
D='/usr/share/fonts/truetype/dejavu/'
src={'Sans-Regular':'DejaVuSans.ttf','Sans-Bold':'DejaVuSans-Bold.ttf','Serif-Regular':'DejaVuSerif.ttf','Serif-Bold':'DejaVuSerif-Bold.ttf','Mono-Regular':'DejaVuSansMono.ttf','Mono-Bold':'DejaVuSansMono-Bold.ttf'}
for k,fn in src.items():
    tgt=TTFont(f'fonts/{k}.ttf'); dv=TTFont(D+fn)
    if 0x20BA in tgt.getBestCmap(): print(k,'has'); continue
    gname=dv.getBestCmap()[0x20BA]
    # scale DejaVu glyph so its cap height matches Liberation's 'T'
    def h(f,ch):
        g=f['glyf'][f.getBestCmap()[ord(ch)]]; g.recalcBounds(f['glyf']); return g.yMax
    sc=h(tgt,'T')/h(dv,'T')
    dg=dv.getGlyphSet()[gname]
    adv=dv['hmtx'][gname][0]*sc
    if k.startswith('Mono'): adv=tgt['hmtx'][tgt.getBestCmap()[ord('T')]][0]
    xoff=(adv-dv['hmtx'][gname][0]*sc)/2
    pen=TTGlyphPen(None); dg.draw(TransformPen(pen,(sc,0,0,sc,xoff,0)))
    g=pen.glyph()
    order=tgt.getGlyphOrder()+['uni20BA']; tgt.setGlyphOrder(order)
    tgt['glyf'].glyphs['uni20BA']=g; tgt['glyf'].glyphOrder=order
    g.recalcBounds(tgt['glyf'])
    tgt['hmtx'].metrics['uni20BA']=(round(adv), g.xMin if hasattr(g,'xMin') else 0)
    for t in tgt['cmap'].tables:
        if t.isUnicode(): t.cmap[0x20BA]='uni20BA'
    tgt['maxp'].numGlyphs=len(order)
    if 'post' in tgt: tgt['post'].formatType=3.0
    tgt.save(f'fonts/{k}.ttf'); print(k,'patched',round(sc,3))
