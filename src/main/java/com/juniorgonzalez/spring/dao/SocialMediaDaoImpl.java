package com.juniorgonzalez.spring.dao;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.juniorgonzalez.spring.model.SocialMedia;
import com.juniorgonzalez.spring.model.TeacherSocialMedia;

import java.util.List;

@Repository
@Transactional
public class SocialMediaDaoImpl extends AbstractSession implements SocialMediaDao{


    @Override
    public void saveSocialMedia(SocialMedia socialMedia) {

         getSession().persist(socialMedia);
    }

    @Override
    public void deleteSocialMediaById(Long id) {

        SocialMedia socialMedia = findById(id);

        if ( socialMedia != null) {
            getSession().delete(socialMedia);
        }

    }

    @Override
    public void updateSocialMedia(SocialMedia socialMedia) {

        getSession().update(socialMedia);

    }

    @Override
    public List<SocialMedia> findAllSocialMedias() {

        return getSession().createQuery("from SocialMedia ").list();
    }

    @Override
    public SocialMedia findById(Long idSocialMedia) {

        return (SocialMedia) getSession().get(SocialMedia.class, idSocialMedia);
    }

    @Override
    public SocialMedia findByName(String name) {
        return getSession().createQuery("from SocialMedia where name = :name", SocialMedia.class)
                .setParameter("name", name).uniqueResult();
    }

    @Override
    public TeacherSocialMedia findSocialMediaByIdAndName(Long idSocialMedia, String nickname) {
        return getSession().createQuery(
                "select tsm from TeacherSocialMedia tsm where tsm.socialMedia.idSocialMedia = :id"
                        + " and tsm.nickname = :nickname", TeacherSocialMedia.class)
                .setParameter("id", idSocialMedia)
                .setParameter("nickname", nickname).uniqueResult();
    }
}
